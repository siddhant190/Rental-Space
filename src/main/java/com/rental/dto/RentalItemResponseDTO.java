package com.rental.dto;

import com.rental.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentalItemResponseDTO {
    private String id;
    private String title;
    private String description;
    private BigDecimal price;
    private String priceUnit;
    private List<String> imageUrls;
    private String city;
    private String state;
    private String category;
    private String subCategory;
    private String minRentPeriod;
    private String maxRentPeriod;
    private BigDecimal securityDeposit;
    private GeoJsonPoint location;
    private Status status;
    private Long viewCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
