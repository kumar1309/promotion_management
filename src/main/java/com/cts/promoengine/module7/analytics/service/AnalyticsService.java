package com.cts.promoengine.module7.analytics.service;

import com.cts.promoengine.common.enums.EventType;
import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.module1.identity.entity.Customer;
import com.cts.promoengine.module7.analytics.dto.AnalyticsSummaryDto;
import com.cts.promoengine.module7.analytics.entity.Analytics;
import com.cts.promoengine.module7.analytics.repository.AnalyticsRepository;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AnalyticsRepository analyticsRepository;

    public void logRedeem(Customer customer, ReferenceType type, Long referenceId, BigDecimal amount) {
        Analytics analytics = new Analytics();
        analytics.setCustomer(customer);
        analytics.setEventType(EventType.REDEEM);
        analytics.setReferenceType(type);
        analytics.setReferenceId(referenceId);
        analytics.setAmount(amount);
        analyticsRepository.save(analytics);
    }

    public List<AnalyticsSummaryDto> summary() {
        return Arrays.stream(ReferenceType.values())
                .map(type -> {
                    List<Analytics> rows = analyticsRepository.findByReferenceType(type);
                    BigDecimal totalAmount = rows.stream()
                            .map(Analytics::getAmount)
                            .filter(a -> a != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    return new AnalyticsSummaryDto(type, rows.size(), totalAmount);
                })
                .toList();
    }
}
