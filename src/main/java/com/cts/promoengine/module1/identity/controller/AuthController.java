package com.cts.promoengine.module1.identity.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.module1.identity.dto.AuthResponse;
import com.cts.promoengine.module1.identity.dto.LoginRequest;
import com.cts.promoengine.module1.identity.dto.SignupRequest;
import com.cts.promoengine.module1.identity.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Login successful")
                .data(authService.login(request))
                .build());
    }

    @PostMapping("/customer/signup")
    public ResponseEntity<ApiResponse<AuthResponse>> customerSignup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.ok(ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Customer signup successful")
                .data(authService.customerSignup(request))
                .build());
    }

    @GetMapping("/oauth2/success")
    public ResponseEntity<ApiResponse<String>> oauth2Success() {
        return ResponseEntity.ok(ApiResponse.<String>builder()
                .success(true)
                .message("Google OAuth login success")
                .data("Use /oauth2/authorization/google to initiate OAuth login")
                .build());
    }
}
