package com.cts.promoengine.dto;

import com.cts.promoengine.enums.ApprovalStatus;
import com.cts.promoengine.enums.DiscountType;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CouponGetDto {
    private Long couponId;
    private String couponCode;
    private String couponName;
    private String description;
    private ApprovalStatus status;
    private Integer usageLimit;
    private Integer usageCount;
    private DiscountType discountType;
    private BigDecimal amount;
    private BigDecimal minCartValue;
    private BigDecimal maxDiscount;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long createdBy;
}
