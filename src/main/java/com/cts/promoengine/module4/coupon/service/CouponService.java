package com.cts.promoengine.module4.coupon.service;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.common.exception.BusinessException;
import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module4.coupon.dto.CreateCouponRequest;
import com.cts.promoengine.module4.coupon.entity.Coupon;
import com.cts.promoengine.module4.coupon.repository.CouponRepository;
import com.cts.promoengine.module8.notification.service.NotificationService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final NotificationService notificationService;

    public Coupon create(CreateCouponRequest request, Long createdBy) {
        if (couponRepository.findByCouponCode(request.getCouponCode()).isPresent()) {
            throw new BusinessException("Coupon code already exists");
        }

        Coupon coupon = new Coupon();
        coupon.setCouponCode(request.getCouponCode());
        coupon.setCouponName(request.getCouponName());
        coupon.setDescription(request.getDescription());
        coupon.setUsageLimit(request.getUsageLimit());
        coupon.setDiscountType(request.getDiscountType());
        coupon.setAmount(request.getAmount());
        coupon.setMinCartValue(request.getMinCartValue());
        coupon.setMaxDiscount(request.getMaxDiscount());
        coupon.setStartDate(request.getStartDate());
        coupon.setEndDate(request.getEndDate());
        coupon.setStatus(ApprovalStatus.PENDING);
        coupon.setCreatedBy(createdBy);

        Coupon saved = couponRepository.save(coupon);
        notificationService.notifyStoreManagers("Coupon pending approval: " + saved.getCouponCode(), ReferenceType.COUPON, createdBy);
        return saved;
    }

    public Coupon approveOrReject(Long id, ApprovalStatus status) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon not found"));
        coupon.setStatus(status);
        return couponRepository.save(coupon);
    }

    public Coupon getByCode(String code) {
        return couponRepository.findByCouponCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon not found"));
    }

    public void incrementUsage(Coupon coupon) {
        if (coupon.getUsageCount() >= coupon.getUsageLimit()) {
            throw new BusinessException("Coupon usage limit exceeded");
        }
        coupon.setUsageCount(coupon.getUsageCount() + 1);
        couponRepository.save(coupon);
    }

    public List<Coupon> activeCoupons() {
        LocalDate today = LocalDate.now();
        return couponRepository.findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                ApprovalStatus.APPROVED, today, today);
    }

    public List<Coupon> all() {
        return couponRepository.findAll();
    }
}
