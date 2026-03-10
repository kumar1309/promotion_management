package com.cts.promoengine.module4.coupon.dto;

import com.cts.promoengine.common.enums.DiscountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

@Data
public class CreateCouponRequest {
    @NotBlank
    private String couponCode;
    @NotBlank
    private String couponName;
    private String description;
    @NotNull
    private Integer usageLimit;
    @NotNull
    private DiscountType discountType;
    @NotNull
    private BigDecimal amount;
    @NotNull
    private BigDecimal minCartValue;
    private BigDecimal maxDiscount;
    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;
}
