package com.rental.service;
import com.rental.dto.RentalItemDTO;
import com.rental.dto.RentalItemResponseDTO;
import com.rental.entity.RentalItem;
import com.rental.enums.Status;
import com.rental.exception.ApiException;
import com.rental.repository.RentalItemRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RentalItemService {

    private final RentalItemRepo rentalItemRepo;
    private final AWSService awsService;
    private final ModelMapper modelMapper;

    public RentalItem createRentalItem(String userId, RentalItemDTO dto) {
        List<String> imageUrls = dto.getImages().stream()
                .map(file -> {
                    try {
                        return awsService.uploadFile(file);
                    } catch (IOException e) {
                        log.error("Error uploading file: {}", file.getOriginalFilename(), e);
                        throw new RuntimeException("Failed to upload file: " + file.getOriginalFilename());
                    }
                })
                .collect(Collectors.toList());

        GeoJsonPoint location = (dto.getLatitude() != null && dto.getLongitude() != null)
                ? new GeoJsonPoint(dto.getLongitude(), dto.getLatitude()) : null;

        RentalItem item = RentalItem.builder()
                .userId(userId)
                .title(dto.getTitle())
                .imageUrls(imageUrls)
                .description(dto.getDescription())
                .price(dto.getPrice())
                .priceUnit(dto.getPriceUnit())
                .state(dto.getState())
                .city(dto.getCity())
                .securityDeposit(dto.getSecurityDeposit())
                .minRentPeriod(dto.getMinRentPeriod())
                .maxRentPeriod(dto.getMaxRentPeriod())
                .termsAndConditions(dto.getTermsAndConditions())
                .status(Status.ACTIVE)
                .category(dto.getCategory())
                .subCategory(dto.getSubCategory())
                .location(location)
                .viewCount(0L)
                .build();

        return rentalItemRepo.save(item);
    }

    public List<RentalItemResponseDTO> getAllRentalItem() {
        List<RentalItem> allRentalItems = rentalItemRepo.findAll();
        return allRentalItems.stream()
                .map(item -> modelMapper.map(item, RentalItemResponseDTO.class))
                .collect(Collectors.toList());
    }

    public List<RentalItemResponseDTO> getAllUserRentalItem(String userId) {
        List<RentalItem> allRentalItems = rentalItemRepo.findAllByUserId(userId);
        return allRentalItems.stream()
                .map(item -> modelMapper.map(item, RentalItemResponseDTO.class))
                .collect(Collectors.toList());
    }

    public RentalItemDTO getItemByIdAndIncrementView(String itemId) {
        RentalItem item = rentalItemRepo.findById(itemId)
                .orElseThrow(() -> new ApiException("Item not found"));
        item.setViewCount(item.getViewCount() + 1);
        RentalItem item2 = rentalItemRepo.save(item);
        return modelMapper.map(item2, RentalItemDTO.class);
    }

    public RentalItem updateRentalItem(String userId, String itemId, RentalItemDTO dto) {
        RentalItem item = rentalItemRepo.findById(itemId)
                .orElseThrow(() -> new ApiException("Rental item not found"));

        if (!item.getUserId().equals(userId)) {
            throw new ApiException("Unauthorized to update this item");
        }

        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setPriceUnit(dto.getPriceUnit());
        item.setState(dto.getState());
        item.setCity(dto.getCity());
        item.setSecurityDeposit(dto.getSecurityDeposit());
        item.setMinRentPeriod(dto.getMinRentPeriod());
        item.setMaxRentPeriod(dto.getMaxRentPeriod());
        item.setTermsAndConditions(dto.getTermsAndConditions());
        item.setCategory(dto.getCategory());
        item.setSubCategory(dto.getSubCategory());

        if (dto.getLatitude() != null && dto.getLongitude() != null) {
            item.setLocation(new GeoJsonPoint(dto.getLongitude(), dto.getLatitude()));
        }

        if (dto.getImages() != null && !dto.getImages().isEmpty()) {
            awsService.deleteImages(item.getImageUrls());
            List<String> uploadedUrls = dto.getImages().stream()
                    .map(file -> {
                        try {
                            return awsService.uploadFile(file);
                        } catch (IOException e) {
                            log.error("Error uploading file: {}", file.getOriginalFilename(), e);
                            throw new RuntimeException("Failed to upload file: " + file.getOriginalFilename());
                        }
                    })
                    .toList();

            item.setImageUrls(uploadedUrls);
        }
        return rentalItemRepo.save(item);
    }

    public void deleteRentalItem(String userId, String itemId) {
        RentalItem item = rentalItemRepo.findById(itemId)
                .orElseThrow(() -> new ApiException("Rental item not found"));
        if (!item.getUserId().equals(userId)) {
            throw new ApiException("Unauthorized to delete this item");
        }
        awsService.deleteImages(item.getImageUrls());
        rentalItemRepo.delete(item);
    }

    public RentalItem updateStatus(String itemId, Status newStatus, String userId) {
        RentalItem item = rentalItemRepo.findById(itemId)
                .orElseThrow(() -> new ApiException("Item not found"));

        if (!item.getUserId().equals(userId)) {
            throw new ApiException("You are not authorized to update this item");
        }

        item.setStatus(newStatus);
        return rentalItemRepo.save(item);
    }

}
