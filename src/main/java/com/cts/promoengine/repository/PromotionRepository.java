package com.cts.promoengine.repository;

import com.cts.promoengine.entity.Promotion;
import com.cts.promoengine.enums.ApprovalStatus;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    List<Promotion> findByStatus(ApprovalStatus status);
    List<Promotion> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(ApprovalStatus status, LocalDate startDate, LocalDate endDate);
}
