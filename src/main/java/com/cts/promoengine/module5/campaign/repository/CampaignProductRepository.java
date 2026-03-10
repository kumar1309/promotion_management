package com.cts.promoengine.module5.campaign.repository;

import com.cts.promoengine.module5.campaign.entity.CampaignProduct;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignProductRepository extends JpaRepository<CampaignProduct, Long> {
    List<CampaignProduct> findByProduct_ProductId(Long productId);
    List<CampaignProduct> findByCampaign_CampaignId(Long campaignId);
}
