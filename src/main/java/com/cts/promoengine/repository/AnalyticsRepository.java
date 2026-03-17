package com.cts.promoengine.repository;

import com.cts.promoengine.entity.Analytics;
import com.cts.promoengine.enums.ReferenceType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository extends JpaRepository<Analytics, Long> {
    List<Analytics> findByReferenceType(ReferenceType referenceType);
}
