package com.rental.controller;

import com.rental.dto.RentalItemDTO;
import com.rental.dto.RentalItemResponseDTO;
import com.rental.entity.RentalItem;
import com.rental.enums.Status;
import com.rental.service.RentalItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/rental-items")
@RequiredArgsConstructor
@Slf4j
public class RentalItemController {

    private final RentalItemService rentalItemService;

    @PostMapping("/add-item")
    public ResponseEntity<String> uploadRentalItem(
            @Validated @ModelAttribute RentalItemDTO rentalItemDTO,
            Authentication authentication) throws IOException {
        String userId = authentication.getName();
        RentalItem createdItem = rentalItemService.createRentalItem(userId, rentalItemDTO);
        log.info("Rental item added : {}", createdItem);
        return new ResponseEntity<>("Rental item added successfully", HttpStatus.CREATED);
    }

    @GetMapping("/get-user-items")
    public ResponseEntity<List<RentalItemResponseDTO>> fetchUserUploadedRentalItem(Authentication authentication) {
        List<RentalItemResponseDTO> allRentalItem = rentalItemService.getAllUserRentalItem(authentication.getName());
        return new ResponseEntity<>(allRentalItem, HttpStatus.CREATED);
    }


    @PutMapping("/update-item/{itemId}")
    public ResponseEntity<RentalItem> updateRentalItem(@PathVariable String itemId,
                                                       @Validated @ModelAttribute RentalItemDTO dto,
                                                       Authentication authentication) {
        String userId = authentication.getName();
        log.info("Updating rental item {} for user {}", itemId, userId);
        RentalItem updatedItem = rentalItemService.updateRentalItem(userId, itemId, dto);
        log.info("Rental item {} updated by user {}", itemId, userId);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/delete-item/{itemId}")
    public ResponseEntity<String> deleteRentalItem(@PathVariable String itemId,
                                                   Authentication authentication) {
        String userId = authentication.getName();
        log.info("Deleting rental item {} for user {}", itemId, userId);
        rentalItemService.deleteRentalItem(userId, itemId);
        log.info("Rental item {} deleted by user {}", itemId, userId);
        return ResponseEntity.ok("Item deleted successfully");
    }

    @PatchMapping("/{itemId}/status")
    public ResponseEntity<RentalItem> updateStatus(@PathVariable String itemId,
                                                   @RequestParam Status status,
                                                   Authentication authentication) {
        String userId = authentication.getName();
        log.info("Item updated userid {}", userId);
        RentalItem updatedItem = rentalItemService.updateStatus(itemId, status, userId);
        log.info("Item updated {}", updatedItem);
        return ResponseEntity.ok(updatedItem);
    }

}
