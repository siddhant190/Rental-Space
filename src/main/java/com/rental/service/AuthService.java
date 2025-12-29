package com.rental.service;


import com.rental.dto.LoginDTO;
import com.rental.dto.RegisterDTO;
import com.rental.entity.User;
import com.rental.exception.ApiException;
import com.rental.repository.UserRepo;
import com.rental.utils.JWTUtil;
import com.rental.utils.VerificationCodeStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserRepo userRepo;
    private final EmailService emailService;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final SMSService smsService;
    private final VerificationCodeStore otpStore;

    @Transactional
    public void register(RegisterDTO registerDTO) {
        if (userRepo.existsByEmail(registerDTO.getEmail())) throw new ApiException("Email already registered");
        String code = generateOtp();
        User user = User.builder()
                .name(registerDTO.getName())
                .email(registerDTO.getEmail())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .build();
        userRepo.save(user);
        otpStore.saveOtp(user.getEmail(), code);
        emailService.sendVerificationEmail(registerDTO.getEmail(), code);
        log.info("User registered and verification email sent to {}", registerDTO.getEmail());
    }

    public void verifyEmail(String email, String code) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new ApiException("User not found"));
        if (!otpStore.isValidOtp(email, code)) throw new ApiException("Invalid code");
        user.setVerified(true);
        userRepo.save(user);
        log.info("User {} verified", email);
        jwtUtil.generateToken(user.getId());
    }

    public String login(LoginDTO loginDTO) {
        User user = userRepo.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new ApiException("Invalid email or password"));
        if (!Boolean.TRUE.equals(user.isVerified())) {
            throw new ApiException("Email not verified. Please verify before logging in.");
        }
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            log.warn("Login failed: incorrect password for {}", loginDTO.getEmail());
            throw new ApiException("Invalid email or password");
        }
        log.info("User {} logged in", loginDTO.getEmail());
        return jwtUtil.generateToken(user.getEmail());
    }

    public void sendOtp(String mobile) {
        String otp = generateOtp();
        otpStore.saveOtp(mobile, otp);
        smsService.sendOtp(mobile, "Your OTP is: " + otp);
    }

    public String verifyOtp(String mobile, String otp) {
         if (otpStore.isValidOtp(mobile, otp)) {
             User user = userRepo.findByMobile(mobile).orElseGet(() ->
                 userRepo.save(User.builder()
                         .mobile(mobile)
                         .name("User")
                         .isVerified(true)
                         .isMobileUser(true)
                         .roles(Set.of("ROLE_USER"))
                         .build())
             );
             return jwtUtil.generateToken(user.getId());
         }

        throw new ApiException("Invalid code");
    }

    private String generateOtp() {
        return String.valueOf(new Random().nextInt(900000) + 100000); // 6-digit OTP
    }

}
