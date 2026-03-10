package com.cts.promoengine.module5.campaign.repository;

import com.cts.promoengine.module5.campaign.entity.CampaignCategory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignCategoryRepository extends JpaRepository<CampaignCategory, Long> {
    List<CampaignCategory> findByCategory_CategoryId(Long categoryId);
    List<CampaignCategory> findByCampaign_CampaignId(Long campaignId);
}
