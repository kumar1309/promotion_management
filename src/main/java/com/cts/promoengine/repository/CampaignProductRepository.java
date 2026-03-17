package com.cts.promoengine.repository;

import com.cts.promoengine.entity.CampaignProduct;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface CampaignProductRepository extends JpaRepository<CampaignProduct, Long> {
    List<CampaignProduct> findByCampaign_CampaignId(Long id);
    List<CampaignProduct> findByProduct_ProductId(Long id);

    @Transactional
    void deleteByCampaign_CampaignId(Long id);

    @Transactional
    void deleteByProduct_ProductId(Long id);
}
