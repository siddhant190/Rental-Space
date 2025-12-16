package com.rental.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VerifyEmailDTO {
    private String email;
    @Size(min = 6, message = "Invalid OTP, Enter valid  6 digit number")
    private String code;
}
