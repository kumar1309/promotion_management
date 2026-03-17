package com.cts.promoengine.repository;

import com.cts.promoengine.entity.InternalUser;
import com.cts.promoengine.enums.Role;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternalUserRepository extends JpaRepository<InternalUser, Long> {
    Optional<InternalUser> findByEmail(String email);
    List<InternalUser> findByRole(Role role);
}
