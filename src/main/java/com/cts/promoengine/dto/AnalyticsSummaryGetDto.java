package com.cts.promoengine.dto;

import com.cts.promoengine.enums.ReferenceType;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnalyticsSummaryGetDto {
    private ReferenceType referenceType;
    private long totalEvents;
    private BigDecimal totalAmount;
}
