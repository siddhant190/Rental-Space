package com.rental.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequestDTO {
    private String keyword;
    private String category;
    private String subCategory;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String city;
    private String state;
    private Double latitude;
    private Double longitude;
    private Double radiusKm; // Search radius in kilometers
    private String sortBy; // price_asc, price_desc, date_desc, distance, popularity
    private Integer page;
    private Integer size;
}
