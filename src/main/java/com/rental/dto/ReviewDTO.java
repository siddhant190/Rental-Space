package com.rental.dto;

import lombok.Data;

@Data
public class ReviewDTO {
    private String itemId;
    private String comment;
    private int rating;
}
