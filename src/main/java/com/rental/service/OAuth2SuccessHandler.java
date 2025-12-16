package com.rental.service;

import com.rental.entity.User;
import com.rental.repository.UserRepo;
import com.rental.utils.JWTUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    private final UserRepo userRepo;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        User user = userRepo.findByEmail(email).orElseGet(() -> userRepo.save(User.builder()
                .email(email)
                .name(oAuth2User.getName())
                .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                .isGoogleUser(true)
                .isVerified(true)
                .roles(Set.of("USER"))
                .build()));

        String token = jwtUtil.generateToken(user.getEmail());
        log.info("Google login successful for {}, token issued", email);

        response.setContentType("application/json");
        response.getWriter().write("{\"token\":\"" + token + "\"}");
    }
}

