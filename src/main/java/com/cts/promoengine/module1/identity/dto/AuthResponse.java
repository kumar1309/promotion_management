package com.cts.promoengine.module1.identity.dto;

import com.cts.promoengine.common.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String token;
    private String email;
    private Role role;
}
