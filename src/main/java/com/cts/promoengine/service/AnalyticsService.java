package com.cts.promoengine.service;

import com.cts.promoengine.dto.AnalyticsSummaryGetDto;
import com.cts.promoengine.entity.Analytics;
import com.cts.promoengine.entity.Customer;
import com.cts.promoengine.enums.EventType;
import com.cts.promoengine.enums.ReferenceType;
import com.cts.promoengine.repository.AnalyticsRepository;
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

    public List<AnalyticsSummaryGetDto> summary() {
        return Arrays.stream(ReferenceType.values())
                .map(type -> {
                    List<Analytics> rows = analyticsRepository.findByReferenceType(type);
                    BigDecimal totalAmount = rows.stream()
                            .map(Analytics::getAmount)
                            .filter(amount -> amount != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    return new AnalyticsSummaryGetDto(type, rows.size(), totalAmount);
                })
                .toList();
    }
}
