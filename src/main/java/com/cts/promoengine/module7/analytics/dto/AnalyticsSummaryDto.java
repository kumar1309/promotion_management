package com.cts.promoengine.module7.analytics.dto;

import com.cts.promoengine.common.enums.ReferenceType;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnalyticsSummaryDto {
    private ReferenceType referenceType;
    private long totalEvents;
    private BigDecimal totalAmount;
}
