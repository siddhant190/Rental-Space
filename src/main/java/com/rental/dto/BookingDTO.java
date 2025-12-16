package com.rental.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDTO {
    private String itemId;
    private LocalDate startDate;
    private LocalDate endDate;
}

