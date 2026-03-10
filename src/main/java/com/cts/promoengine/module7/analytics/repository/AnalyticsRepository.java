package com.cts.promoengine.module7.analytics.repository;

import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.module7.analytics.entity.Analytics;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository extends JpaRepository<Analytics, Long> {
    List<Analytics> findByReferenceType(ReferenceType referenceType);
}
