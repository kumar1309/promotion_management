package com.cts.promoengine.repository;

import com.cts.promoengine.entity.CampaignCategory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface CampaignCategoryRepository extends JpaRepository<CampaignCategory, Long> {
    List<CampaignCategory> findByCampaign_CampaignId(Long id);
    List<CampaignCategory> findByCategory_CategoryId(Long id);

    @Transactional
    void deleteByCampaign_CampaignId(Long id);

    @Transactional
    void deleteByCategory_CategoryId(Long id);
}
