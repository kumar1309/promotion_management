package com.cts.promoengine.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CheckoutGetDto {
    private Long orderId;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal finalAmount;
    private String appliedPromotions;
    private String appliedCampaigns;
    private String appliedCoupon;
}
