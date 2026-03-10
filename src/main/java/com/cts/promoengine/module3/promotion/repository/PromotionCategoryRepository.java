package com.cts.promoengine.module3.promotion.repository;

import com.cts.promoengine.module3.promotion.entity.PromotionCategory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionCategoryRepository extends JpaRepository<PromotionCategory, Long> {
    List<PromotionCategory> findByPromotion_PromotionId(Long promotionId);
    List<PromotionCategory> findByCategory_CategoryId(Long categoryId);
}
