package com.cts.promoengine.module5.campaign.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import com.cts.promoengine.module5.campaign.entity.Campaign;
import com.cts.promoengine.module5.campaign.repository.CampaignCategoryRepository;
import com.cts.promoengine.module5.campaign.repository.CampaignProductRepository;
import com.cts.promoengine.module5.campaign.repository.CampaignRepository;
import com.cts.promoengine.module8.notification.service.NotificationService;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {

    @Mock
    private CampaignRepository campaignRepository;
    @Mock
    private CampaignProductRepository campaignProductRepository;
    @Mock
    private CampaignCategoryRepository campaignCategoryRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private CampaignService campaignService;

    @Test
    void activeByAge_ShouldFilterBySegment() {
        Campaign c1 = new Campaign();
        c1.setMinAge(10);
        c1.setMaxAge(20);
        c1.setStatus(ApprovalStatus.APPROVED);

        Campaign c2 = new Campaign();
        c2.setMinAge(21);
        c2.setMaxAge(30);
        c2.setStatus(ApprovalStatus.APPROVED);

        LocalDate today = LocalDate.now();
        when(campaignRepository.findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                ApprovalStatus.APPROVED, today, today)).thenReturn(List.of(c1, c2));

        List<Campaign> result = campaignService.activeByAge(18);
        assertEquals(1, result.size());
    }
}
