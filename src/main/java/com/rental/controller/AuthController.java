package com.rental.controller;


import com.rental.dto.LoginDTO;
import com.rental.dto.RegisterDTO;
import com.rental.dto.VerifyEmailDTO;
import com.rental.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterDTO request) {
        log.info("Register request for email: {}", request.getEmail());
        authService.register(request);
        return ResponseEntity.ok("Registration successful. Please check your email for the OTP.");
    }

    @PostMapping("/verify-email")
    public ResponseEntity<String> verifyEmail(@Valid @RequestBody VerifyEmailDTO request) {
        log.info("Verifying email {} with OTP", request.getEmail());
        authService.verifyEmail(request.getEmail(), request.getCode());
        return ResponseEntity.ok("Email verified successfully.");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginDTO request) {
        log.info("Login request for email: {}", request.getEmail());
        String token = authService.login(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam(required = true) String mobile) {
        authService.sendOtp(mobile);
        return ResponseEntity.ok("OTP sent successfully");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestParam(required = true) String mobile, @RequestParam(required = true) String otp) {
        String token = authService.verifyOtp(mobile, otp);
        return ResponseEntity.ok(token);
    }


}
