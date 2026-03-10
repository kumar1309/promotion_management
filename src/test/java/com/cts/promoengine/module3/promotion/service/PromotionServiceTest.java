package com.cts.promoengine.module3.promotion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.cts.promoengine.common.enums.DiscountType;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import com.cts.promoengine.module3.promotion.dto.CreatePromotionRequest;
import com.cts.promoengine.module3.promotion.entity.Promotion;
import com.cts.promoengine.module3.promotion.repository.PromotionCategoryRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionProductRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionRepository;
import com.cts.promoengine.module8.notification.service.NotificationService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PromotionServiceTest {

    @Mock
    private PromotionRepository promotionRepository;
    @Mock
    private PromotionProductRepository promotionProductRepository;
    @Mock
    private PromotionCategoryRepository promotionCategoryRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private PromotionService promotionService;

    @Test
    void create_ShouldPersistAndNotifyStoreManager() {
        CreatePromotionRequest req = new CreatePromotionRequest();
        req.setName("Weekend Offer");
        req.setDiscountType(DiscountType.PERCENTAGE);
        req.setDiscountValue(BigDecimal.valueOf(10));
        req.setStartDate(LocalDate.now());
        req.setEndDate(LocalDate.now().plusDays(7));
        req.setType("PRODUCT");
        req.setProductIds(List.of());
        req.setCategoryIds(List.of());

        Promotion saved = new Promotion();
        saved.setPromotionId(1L);
        saved.setName("Weekend Offer");

        when(promotionRepository.save(any(Promotion.class))).thenReturn(saved);

        Promotion result = promotionService.create(req, 99L);

        assertEquals(1L, result.getPromotionId());
        verify(notificationService).notifyStoreManagers(any(), any(), any());
    }
}
