package com.cts.promoengine.module1.identity.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.module1.identity.dto.CreateInternalUserRequest;
import com.cts.promoengine.module1.identity.entity.InternalUser;
import com.cts.promoengine.module1.identity.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AuthService authService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<InternalUser>> createInternalUser(@Valid @RequestBody CreateInternalUserRequest request) {
        return ResponseEntity.ok(ApiResponse.<InternalUser>builder()
                .success(true)
                .message("Internal user created")
                .data(authService.createInternalUser(request))
                .build());
    }
}
