package com.cts.promoengine.module1.identity.repository;

import com.cts.promoengine.common.enums.Role;
import com.cts.promoengine.module1.identity.entity.InternalUser;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternalUserRepository extends JpaRepository<InternalUser, Long> {
    Optional<InternalUser> findByEmail(String email);
    List<InternalUser> findByRole(Role role);
}
