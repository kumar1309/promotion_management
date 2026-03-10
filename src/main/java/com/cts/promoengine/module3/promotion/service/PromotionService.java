package com.cts.promoengine.module3.promotion.service;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import com.cts.promoengine.module3.promotion.dto.CreatePromotionRequest;
import com.cts.promoengine.module3.promotion.entity.Promotion;
import com.cts.promoengine.module3.promotion.entity.PromotionCategory;
import com.cts.promoengine.module3.promotion.entity.PromotionProduct;
import com.cts.promoengine.module3.promotion.repository.PromotionCategoryRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionProductRepository;
import com.cts.promoengine.module3.promotion.repository.PromotionRepository;
import com.cts.promoengine.module8.notification.service.NotificationService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionProductRepository promotionProductRepository;
    private final PromotionCategoryRepository promotionCategoryRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final NotificationService notificationService;

    public Promotion create(CreatePromotionRequest request, Long createdBy) {
        Promotion promotion = new Promotion();
        promotion.setName(request.getName());
        promotion.setDescription(request.getDescription());
        promotion.setDiscountType(request.getDiscountType());
        promotion.setDiscountValue(request.getDiscountValue());
        promotion.setMinAmount(request.getMinAmount());
        promotion.setMinQuantity(request.getMinQuantity());
        promotion.setStartDate(request.getStartDate());
        promotion.setEndDate(request.getEndDate());
        promotion.setType(request.getType());
        promotion.setStatus(ApprovalStatus.PENDING);
        promotion.setCreatedBy(createdBy);
        Promotion saved = promotionRepository.save(promotion);

        if (request.getProductIds() != null) {
            for (Long productId : request.getProductIds()) {
                Product product = productRepository.findById(productId)
                        .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
                PromotionProduct link = new PromotionProduct();
                link.setPromotion(saved);
                link.setProduct(product);
                promotionProductRepository.save(link);
            }
        }

        if (request.getCategoryIds() != null) {
            for (Long categoryId : request.getCategoryIds()) {
                Category category = categoryRepository.findById(categoryId)
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
                PromotionCategory link = new PromotionCategory();
                link.setPromotion(saved);
                link.setCategory(category);
                promotionCategoryRepository.save(link);
            }
        }

        notificationService.notifyStoreManagers("Promotion pending approval: " + saved.getName(), ReferenceType.PROMOTION, createdBy);
        return saved;
    }

    public Promotion approveOrReject(Long promotionId, ApprovalStatus status) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion not found"));
        promotion.setStatus(status);
        return promotionRepository.save(promotion);
    }

    public List<Promotion> activePromotions() {
        LocalDate today = LocalDate.now();
        return promotionRepository.findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                ApprovalStatus.APPROVED, today, today);
    }

    public List<Promotion> all() {
        return promotionRepository.findAll();
    }
}
