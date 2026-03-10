package com.cts.promoengine.module5.campaign.repository;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.module5.campaign.entity.Campaign;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    List<Campaign> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            ApprovalStatus status, LocalDate startDate, LocalDate endDate);
}
