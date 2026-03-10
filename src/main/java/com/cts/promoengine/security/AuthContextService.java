package com.cts.promoengine.security;

import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module1.identity.entity.Customer;
import com.cts.promoengine.module1.identity.entity.InternalUser;
import com.cts.promoengine.module1.identity.repository.CustomerRepository;
import com.cts.promoengine.module1.identity.repository.InternalUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthContextService {

    private final InternalUserRepository internalUserRepository;
    private final CustomerRepository customerRepository;

    public InternalUser currentInternalUser(Authentication authentication) {
        return internalUserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Internal user not found"));
    }

    public Customer currentCustomer(Authentication authentication) {
        return customerRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }
}
