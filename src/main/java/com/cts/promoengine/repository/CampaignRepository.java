package com.cts.promoengine.repository;

import com.cts.promoengine.entity.Campaign;
import com.cts.promoengine.enums.ApprovalStatus;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    List<Campaign> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(ApprovalStatus status, LocalDate startDate, LocalDate endDate);
}
