package com.cts.promoengine.module1.identity.repository;

import com.cts.promoengine.module1.identity.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
