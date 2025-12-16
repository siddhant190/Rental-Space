package com.rental.entity;

import com.rental.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "bookings")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
    @Id
    private String id;

    private String itemId;
    private String renterId; // who is renting
    private String ownerId;  // item owner

    private LocalDate startDate;
    private LocalDate endDate;

    private BigDecimal totalAmount;
    private BookingStatus status; // PENDING, CONFIRMED, CANCELLED, COMPLETED

    @CreatedDate
    private LocalDateTime createdAt;
}

