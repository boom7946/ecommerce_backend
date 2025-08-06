package com.ecommerce.service;

import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.security.JwtUtil;

import io.jsonwebtoken.JwtException;

import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.RegisterRequest;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (userRepo.existsByUsername(request.username())) {
            return new AuthResponse("Register failed: Username already exists");
        }

        try {
            var user = User.builder()
                    .username(request.username())
                    .password(passwordEncoder.encode(request.password()))
                    .role("USER")
                    .build();

            userRepo.save(user);

            return new AuthResponse("Register success");
        } catch (Exception e) {
            return new AuthResponse("Register failed: " + e.getMessage());
        }
    }

    public ResponseEntity<?> login(LoginRequest request) {
        var user = userRepo.findByUsername(request.username());
        if (user.isEmpty() || !passwordEncoder.matches(request.password(), user.get().getPassword())) {
            Map<String, String> error = Map.of("message", "Invalid credentials");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }
        String token = jwtUtil.generateAccessToken(user.get().getUsername());
        String refresh = jwtUtil.generateRefreshToken(user.get().getUsername());
        return ResponseEntity.ok(Map.of(
                "accessToken", token,
                "refreshToken", refresh));
    }

    public ResponseEntity<?> refresh(Map<String, String> payload) {
        String refreshToken = payload.get("refresh_tokec");
        try {
            String username = jwtUtil.validateRefreshToken(refreshToken);
            String newAccessToken = jwtUtil.generateAccessToken(username);
            String newRefreshToken = jwtUtil.generateRefreshToken(username);
            return ResponseEntity.ok(Map.of(
                    "accessToken", newAccessToken,
                    "refreshToken", newRefreshToken));
        } catch (JwtException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid refresh token"));
        }
    }

}