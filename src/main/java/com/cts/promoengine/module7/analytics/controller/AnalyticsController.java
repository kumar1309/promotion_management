package com.cts.promoengine.module7.analytics.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.module7.analytics.dto.AnalyticsSummaryDto;
import com.cts.promoengine.module7.analytics.service.AnalyticsService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @PreAuthorize("hasRole('STORE_MANAGER')")
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<AnalyticsSummaryDto>>> summary() {
        return ResponseEntity.ok(ApiResponse.<List<AnalyticsSummaryDto>>builder()
                .success(true)
                .message("Analytics summary fetched")
                .data(analyticsService.summary())
                .build());
    }
}
