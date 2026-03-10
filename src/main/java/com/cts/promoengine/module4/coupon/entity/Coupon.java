package com.cts.promoengine.module4.coupon.entity;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.common.enums.DiscountType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long couponId;

    private String couponCode;
    private String couponName;
    private String description;

    @Enumerated(EnumType.STRING)
    private ApprovalStatus status;

    private Integer usageLimit;
    private Integer usageCount;

    @Enumerated(EnumType.STRING)
    private DiscountType discountType;

    private BigDecimal amount;
    private BigDecimal minCartValue;
    private BigDecimal maxDiscount;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long createdBy;

    @PrePersist
    void prePersist() {
        if (this.status == null) {
            this.status = ApprovalStatus.PENDING;
        }
        if (this.usageCount == null) {
            this.usageCount = 0;
        }
    }
}
