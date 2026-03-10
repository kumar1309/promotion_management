package com.cts.promoengine.module6.redemption.repository;

import com.cts.promoengine.module6.redemption.entity.Redemption;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RedemptionRepository extends JpaRepository<Redemption, Long> {
    List<Redemption> findByCustomer_CustId(Long customerId);
}
