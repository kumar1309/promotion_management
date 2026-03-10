package com.cts.promoengine.module5.campaign.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module5.campaign.dto.CreateCampaignRequest;
import com.cts.promoengine.module5.campaign.entity.Campaign;
import com.cts.promoengine.module5.campaign.service.CampaignService;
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
@RequestMapping("/api/campaigns")
@RequiredArgsConstructor
public class CampaignController {

    private final CampaignService campaignService;
    private final AuthContextService authContextService;

    @PreAuthorize("hasRole('MARKETING_MANAGER')")
    @PostMapping
    public ResponseEntity<ApiResponse<Campaign>> create(@Valid @RequestBody CreateCampaignRequest request,
                                                        Authentication authentication) {
        Long createdBy = authContextService.currentInternalUser(authentication).getUserId();
        return ResponseEntity.ok(ApiResponse.<Campaign>builder()
                .success(true)
                .message("Campaign created and sent for approval")
                .data(campaignService.create(request, createdBy))
                .build());
    }

    @PreAuthorize("hasRole('STORE_MANAGER')")
    @PatchMapping("/{campaignId}/status")
    public ResponseEntity<ApiResponse<Campaign>> updateStatus(@PathVariable Long campaignId,
                                                              @RequestParam ApprovalStatus status) {
        return ResponseEntity.ok(ApiResponse.<Campaign>builder()
                .success(true)
                .message("Campaign status updated")
                .data(campaignService.approveOrReject(campaignId, status))
                .build());
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Campaign>>> active(@RequestParam Integer age) {
        return ResponseEntity.ok(ApiResponse.<List<Campaign>>builder()
                .success(true)
                .message("Active campaigns")
                .data(campaignService.activeByAge(age))
                .build());
    }

    @PreAuthorize("hasAnyRole('MARKETING_MANAGER','STORE_MANAGER')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Campaign>>> all() {
        return ResponseEntity.ok(ApiResponse.<List<Campaign>>builder()
                .success(true)
                .message("Campaigns fetched")
                .data(campaignService.all())
                .build());
    }
}
