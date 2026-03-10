package com.cts.promoengine.module4.coupon.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module4.coupon.dto.CreateCouponRequest;
import com.cts.promoengine.module4.coupon.entity.Coupon;
import com.cts.promoengine.module4.coupon.service.CouponService;
import com.cts.promoengine.security.AuthContextService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;
    private final AuthContextService authContextService;

    @PreAuthorize("hasRole('MARKETING_MANAGER')")
    @PostMapping
    public ResponseEntity<ApiResponse<Coupon>> create(@Valid @RequestBody CreateCouponRequest request,
                                                      Authentication authentication) {
        Long createdBy = authContextService.currentInternalUser(authentication).getUserId();
        return ResponseEntity.ok(ApiResponse.<Coupon>builder()
                .success(true)
                .message("Coupon created and sent for approval")
                .data(couponService.create(request, createdBy))
                .build());
    }

    @PreAuthorize("hasRole('STORE_MANAGER')")
    @PatchMapping("/{couponId}/status")
    public ResponseEntity<ApiResponse<Coupon>> updateStatus(@PathVariable Long couponId,
                                                            @RequestParam ApprovalStatus status) {
        return ResponseEntity.ok(ApiResponse.<Coupon>builder()
                .success(true)
                .message("Coupon status updated")
                .data(couponService.approveOrReject(couponId, status))
                .build());
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Coupon>>> active() {
        return ResponseEntity.ok(ApiResponse.<List<Coupon>>builder()
                .success(true)
                .message("Active coupons")
                .data(couponService.activeCoupons())
                .build());
    }

    @PreAuthorize("hasAnyRole('MARKETING_MANAGER','STORE_MANAGER')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Coupon>>> all() {
        return ResponseEntity.ok(ApiResponse.<List<Coupon>>builder()
                .success(true)
                .message("Coupons fetched")
                .data(couponService.all())
                .build());
    }
}
