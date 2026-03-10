package com.cts.promoengine.module3.promotion.repository;

import com.cts.promoengine.module3.promotion.entity.PromotionProduct;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionProductRepository extends JpaRepository<PromotionProduct, Long> {
    List<PromotionProduct> findByPromotion_PromotionId(Long promotionId);
    List<PromotionProduct> findByProduct_ProductId(Long productId);
}
