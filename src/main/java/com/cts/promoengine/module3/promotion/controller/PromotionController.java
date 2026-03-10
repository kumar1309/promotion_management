package com.cts.promoengine.module3.promotion.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module3.promotion.dto.CreatePromotionRequest;
import com.cts.promoengine.module3.promotion.entity.Promotion;
import com.cts.promoengine.module3.promotion.service.PromotionService;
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
@RequestMapping("/api/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;
    private final AuthContextService authContextService;

    @PreAuthorize("hasRole('MERCHANDISER')")
    @PostMapping
    public ResponseEntity<ApiResponse<Promotion>> create(@Valid @RequestBody CreatePromotionRequest request,
                                                         Authentication authentication) {
        Long createdBy = authContextService.currentInternalUser(authentication).getUserId();
        return ResponseEntity.ok(ApiResponse.<Promotion>builder()
                .success(true)
                .message("Promotion created and sent for approval")
                .data(promotionService.create(request, createdBy))
                .build());
    }

    @PreAuthorize("hasRole('STORE_MANAGER')")
    @PatchMapping("/{promotionId}/status")
    public ResponseEntity<ApiResponse<Promotion>> updateStatus(@PathVariable Long promotionId,
                                                               @RequestParam ApprovalStatus status) {
        return ResponseEntity.ok(ApiResponse.<Promotion>builder()
                .success(true)
                .message("Promotion status updated")
                .data(promotionService.approveOrReject(promotionId, status))
                .build());
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Promotion>>> active() {
        return ResponseEntity.ok(ApiResponse.<List<Promotion>>builder()
                .success(true)
                .message("Active promotions")
                .data(promotionService.activePromotions())
                .build());
    }

    @PreAuthorize("hasAnyRole('MERCHANDISER','STORE_MANAGER')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Promotion>>> all() {
        return ResponseEntity.ok(ApiResponse.<List<Promotion>>builder()
                .success(true)
                .message("Promotions fetched")
                .data(promotionService.all())
                .build());
    }
}
