package com.rental.service;

import com.rental.dto.RentalItemResponseDTO;
import com.rental.dto.SearchRequestDTO;
import com.rental.dto.SearchResponseDTO;
import com.rental.entity.RentalItem;
import com.rental.enums.Status;
import com.rental.repository.RentalItemRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchService {

    private final RentalItemRepo rentalItemRepo;
    private final MongoTemplate mongoTemplate;

    public SearchResponseDTO searchItems(SearchRequestDTO request) {
        Query query = new Query();
        
        // Full-text search
        if (request.getKeyword() != null && !request.getKeyword().trim().isEmpty()) {
            String keyword = request.getKeyword().trim();
            Criteria keywordCriteria = new Criteria().orOperator(
                Criteria.where("title").regex(keyword, "i"),
                Criteria.where("description").regex(keyword, "i"),
                Criteria.where("category").regex(keyword, "i"),
                Criteria.where("subCategory").regex(keyword, "i")
            );
            query.addCriteria(keywordCriteria);
        }

        // Category filtering
        if (request.getCategory() != null && !request.getCategory().isEmpty()) {
            query.addCriteria(Criteria.where("category").is(request.getCategory()));
        }

        // Subcategory filtering
        if (request.getSubCategory() != null && !request.getSubCategory().isEmpty()) {
            query.addCriteria(Criteria.where("subCategory").is(request.getSubCategory()));
        }

        // Price range filtering
        if (request.getMinPrice() != null) {
            query.addCriteria(Criteria.where("price").gte(request.getMinPrice()));
        }
        if (request.getMaxPrice() != null) {
            query.addCriteria(Criteria.where("price").lte(request.getMaxPrice()));
        }

        // Location filtering
        if (request.getCity() != null && !request.getCity().isEmpty()) {
            query.addCriteria(Criteria.where("city").regex(request.getCity(), "i"));
        }
        if (request.getState() != null && !request.getState().isEmpty()) {
            query.addCriteria(Criteria.where("state").regex(request.getState(), "i"));
        }

        // Location-based search with radius
        if (request.getLatitude() != null && request.getLongitude() != null && request.getRadiusKm() != null) {
            double radiusInRadians = request.getRadiusKm() / 6371.0; // Earth radius in km
            org.springframework.data.mongodb.core.geo.GeoJsonPoint point = 
                new org.springframework.data.mongodb.core.geo.GeoJsonPoint(request.getLongitude(), request.getLatitude());
            query.addCriteria(Criteria.where("location").withinSphere(
                new org.springframework.data.geo.Circle(point, radiusInRadians)
            ));
        }

        // Only active items
        query.addCriteria(Criteria.where("status").is(Status.ACTIVE));

        // Sorting
        Pageable pageable = PageRequest.of(
            request.getPage() != null ? request.getPage() : 0,
            request.getSize() != null ? request.getSize() : 20,
            getSort(request.getSortBy())
        );

        long totalItems = mongoTemplate.count(query, RentalItem.class);
        List<RentalItem> items = mongoTemplate.find(query.with(pageable), RentalItem.class);

        List<RentalItemResponseDTO> responseItems = items.stream()
            .map(item -> RentalItemResponseDTO.builder()
                .id(item.getId())
                .title(item.getTitle())
                .description(item.getDescription())
                .price(item.getPrice())
                .priceUnit(item.getPriceUnit())
                .imageUrls(item.getImageUrls())
                .city(item.getCity())
                .state(item.getState())
                .category(item.getCategory())
                .subCategory(item.getSubCategory())
                .minRentPeriod(item.getMinRentPeriod())
                .maxRentPeriod(item.getMaxRentPeriod())
                .securityDeposit(item.getSecurityDeposit())
                .status(item.getStatus())
                .viewCount(item.getViewCount())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build())
            .collect(Collectors.toList());

        return SearchResponseDTO.builder()
            .items(responseItems)
            .totalItems(totalItems)
            .totalPages((int) Math.ceil((double) totalItems / pageable.getPageSize()))
            .currentPage(pageable.getPageNumber())
            .pageSize(pageable.getPageSize())
            .build();
    }

    private Sort getSort(String sortBy) {
        if (sortBy == null) return Sort.by(Sort.Direction.DESC, "createdAt");

        return switch (sortBy.toLowerCase()) {
            case "price_asc" -> Sort.by(Sort.Direction.ASC, "price");
            case "price_desc" -> Sort.by(Sort.Direction.DESC, "price");
            case "date_desc" -> Sort.by(Sort.Direction.DESC, "createdAt");
            case "date_asc" -> Sort.by(Sort.Direction.ASC, "createdAt");
            case "popularity" -> Sort.by(Sort.Direction.DESC, "viewCount");
            default -> Sort.by(Sort.Direction.DESC, "createdAt");
        };
    }

    public List<RentalItemResponseDTO> getPopularItems(int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "viewCount"));
        Page<RentalItem> items = rentalItemRepo.findByStatus(Status.ACTIVE, pageable);
        return items.getContent().stream()
            .map(item -> RentalItemResponseDTO.builder()
                .id(item.getId())
                .title(item.getTitle())
                .description(item.getDescription())
                .price(item.getPrice())
                .priceUnit(item.getPriceUnit())
                .imageUrls(item.getImageUrls())
                .city(item.getCity())
                .state(item.getState())
                .category(item.getCategory())
                .subCategory(item.getSubCategory())
                .status(item.getStatus())
                .viewCount(item.getViewCount())
                .createdAt(item.getCreatedAt())
                .build())
            .collect(Collectors.toList());
    }

    public List<RentalItemResponseDTO> getNearbyItems(double latitude, double longitude, double radiusKm, int limit) {
        double radiusInRadians = radiusKm / 6371.0;
        
        Query query = new Query();
        org.springframework.data.mongodb.core.geo.GeoJsonPoint point = 
            new org.springframework.data.mongodb.core.geo.GeoJsonPoint(longitude, latitude);
        query.addCriteria(Criteria.where("location").withinSphere(
            new org.springframework.data.geo.Circle(point, radiusInRadians)
        ));
        query.addCriteria(Criteria.where("status").is(Status.ACTIVE));
        
        Pageable pageable = PageRequest.of(0, limit);
        List<RentalItem> items = mongoTemplate.find(query.with(pageable), RentalItem.class);
        
        return items.stream()
            .map(item -> RentalItemResponseDTO.builder()
                .id(item.getId())
                .title(item.getTitle())
                .description(item.getDescription())
                .price(item.getPrice())
                .priceUnit(item.getPriceUnit())
                .imageUrls(item.getImageUrls())
                .city(item.getCity())
                .state(item.getState())
                .category(item.getCategory())
                .subCategory(item.getSubCategory())
                .status(item.getStatus())
                .viewCount(item.getViewCount())
                .createdAt(item.getCreatedAt())
                .build())
            .collect(Collectors.toList());
    }
}
