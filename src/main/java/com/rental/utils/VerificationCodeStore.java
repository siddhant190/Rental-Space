package com.rental.utils;

import com.rental.exception.ApiException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class VerificationCodeStore {
    private static final int OTP_EXPIRY_MINUTES = 5;
    private final Map<String, OTPInfo> otpMap = new ConcurrentHashMap<>();

    public void saveOtp(String identifier, String otp) {
        otpMap.put(identifier, new OTPInfo(otp, Instant.now()));
        log.debug("Saved OTP for {}: {}", identifier, otp);
    }

    public boolean isValidOtp(String identifier, String otp) {
        OTPInfo info = otpMap.get(identifier);
        if (info == null) throw new ApiException("No OTP found for verification");

        if (isExpired(info)) {
            otpMap.remove(identifier);
            throw new ApiException("OTP expired");
        }

        if (!info.getOtp().equals(otp)) {
            throw new ApiException("Invalid OTP");
        }

        otpMap.remove(identifier); // one-time use
        return true;
    }

    private boolean isExpired(OTPInfo info) {
        return Duration.between(info.getTimestamp(), Instant.now()).toMinutes() >= OTP_EXPIRY_MINUTES;
    }

    @Data
    @AllArgsConstructor
    private static class OTPInfo {
        private String otp;
        private Instant timestamp;
    }
}
