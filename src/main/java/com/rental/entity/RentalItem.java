package com.rental.entity;

import com.rental.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "rental_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RentalItem {
    @Id
    private String id;
    private String userId;

    private String title;
    private List<String> imageUrls;
    private String description;
    private BigDecimal price;
    private String priceUnit; // per_day, per_hour, etc.

    private String state;
    private String city;
    private BigDecimal securityDeposit;
    private String minRentPeriod;
    private String maxRentPeriod;
    private String termsAndConditions;

    private GeoJsonPoint location;
    private String category;
    private String subCategory;
    private Status status;
    private Long viewCount;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
