package com.cts.promoengine.repository;

import com.cts.promoengine.entity.Coupon;
import com.cts.promoengine.enums.ApprovalStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCouponCode(String couponCode);
    List<Coupon> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(ApprovalStatus status, LocalDate startDate, LocalDate endDate);
}
