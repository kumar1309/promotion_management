package com.cts.promoengine.dto;

import com.cts.promoengine.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthGetDto {
    private String token;
    private String email;
    private Role role;
}
