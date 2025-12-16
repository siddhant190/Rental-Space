package com.rental.dto;

import com.rental.enums.Status;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RentalItemDTO {
    @NotBlank
    private String title;

    @Size(min = 3, max = 20)
    private List<MultipartFile> images;

    @NotBlank
    private String description;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    @NotBlank
    private String priceUnit; // per_day, per_hour, etc.

    @NotBlank
    private String state;

    @NotBlank
    private String city;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal securityDeposit;

    @NotNull
    private String minRentPeriod;

    @NotNull
    private String maxRentPeriod;

    private String termsAndConditions;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;

    @NotNull
    private String category;

    @NotNull
    private String subCategory;

    private Status status;
    private Long viewCount;
}
