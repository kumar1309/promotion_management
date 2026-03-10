package com.cts.promoengine.module4.coupon.repository;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module4.coupon.entity.Coupon;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCouponCode(String code);
    List<Coupon> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            ApprovalStatus status, LocalDate startDate, LocalDate endDate);
}
