package com.cts.promoengine.module6.redemption.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.cts.promoengine.module1.identity.entity.Customer;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionCategoryRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionProductRepository;
import com.cts.promoengine.module3.promotion.service.PromotionService;
import com.cts.promoengine.module4.coupon.service.CouponService;
import com.cts.promoengine.module5.campaign.repository.CampaignCategoryRepository;
import com.cts.promoengine.module5.campaign.repository.CampaignProductRepository;
import com.cts.promoengine.module5.campaign.service.CampaignService;
import com.cts.promoengine.module6.redemption.dto.CheckoutRequest;
import com.cts.promoengine.module6.redemption.entity.Order;
import com.cts.promoengine.module6.redemption.repository.OrderRepository;
import com.cts.promoengine.module6.redemption.repository.RedemptionRepository;
import com.cts.promoengine.module7.analytics.service.AnalyticsService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RedemptionServiceTest {

    @Mock
    private ProductRepository productRepository;
    @Mock
    private PromotionService promotionService;
    @Mock
    private PromotionProductRepository promotionProductRepository;
    @Mock
    private PromotionCategoryRepository promotionCategoryRepository;
    @Mock
    private CampaignService campaignService;
    @Mock
    private CampaignProductRepository campaignProductRepository;
    @Mock
    private CampaignCategoryRepository campaignCategoryRepository;
    @Mock
    private CouponService couponService;
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private RedemptionRepository redemptionRepository;
    @Mock
    private AnalyticsService analyticsService;

    @InjectMocks
    private RedemptionService redemptionService;

    @Test
    void checkout_ShouldCalculateWithoutOffers() {
        Category category = new Category();
        category.setCategoryId(1L);

        Product product = new Product();
        product.setProductId(1L);
        product.setPrice(BigDecimal.valueOf(100));
        product.setCategory(category);

        CheckoutRequest.CartLine line = new CheckoutRequest.CartLine();
        line.setProductId(1L);
        line.setQuantity(2);

        CheckoutRequest request = new CheckoutRequest();
        request.setItems(List.of(line));

        Customer customer = new Customer();
        customer.setAge(20);

        Order order = new Order();
        order.setOrderId(1L);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(promotionService.activePromotions()).thenReturn(List.of());
        when(campaignService.activeByAge(20)).thenReturn(List.of());
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(redemptionRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        var response = redemptionService.checkout(customer, request);

        assertEquals(BigDecimal.valueOf(200.00).setScale(2), response.getFinalAmount());
        assertEquals(1L, response.getOrderId());
    }
}
