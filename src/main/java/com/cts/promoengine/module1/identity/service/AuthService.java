package com.cts.promoengine.module1.identity.service;

import com.cts.promoengine.common.enums.Role;
import com.cts.promoengine.common.exception.BusinessException;
import com.cts.promoengine.module1.identity.dto.AuthResponse;
import com.cts.promoengine.module1.identity.dto.LoginRequest;
import com.cts.promoengine.module1.identity.dto.SignupRequest;
import com.cts.promoengine.module1.identity.entity.Customer;
import com.cts.promoengine.module1.identity.entity.InternalUser;
import com.cts.promoengine.module1.identity.repository.CustomerRepository;
import com.cts.promoengine.module1.identity.repository.InternalUserRepository;
import com.cts.promoengine.security.JwtService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final CustomerRepository customerRepository;
    private final InternalUserRepository internalUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String role = userDetails.getAuthorities().stream().findFirst().map(a -> a.getAuthority().replace("ROLE_", ""))
                .orElse(Role.CUSTOMER.name());

        String token = jwtService.generateToken(userDetails, Map.of("role", role));
        log.info("Login successful for {}", request.getEmail());

        return AuthResponse.builder()
                .token(token)
                .email(request.getEmail())
                .role(Role.valueOf(role))
                .build();
    }

    public AuthResponse customerSignup(SignupRequest request) {
        if (customerRepository.findByEmail(request.getEmail()).isPresent()
                || internalUserRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessException("Email already exists");
        }

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        customer.setPhone(request.getPhone());
        customer.setAge(request.getAge());
        customerRepository.save(customer);

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(userDetails, Map.of("role", Role.CUSTOMER.name()));

        return AuthResponse.builder()
                .token(token)
                .email(request.getEmail())
                .role(Role.CUSTOMER)
                .build();
    }

    public InternalUser createInternalUser(com.cts.promoengine.module1.identity.dto.CreateInternalUserRequest request) {
        if (request.getRole() == Role.ADMIN || request.getRole() == Role.CUSTOMER) {
            throw new BusinessException("Admin can create only Merchandiser, Marketing Manager, Store Manager");
        }
        if (internalUserRepository.findByEmail(request.getEmail()).isPresent()
                || customerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessException("Email already exists");
        }

        InternalUser user = new InternalUser();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        return internalUserRepository.save(user);
    }
}
