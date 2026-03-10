package com.cts.promoengine.module6.redemption.repository;

import com.cts.promoengine.module6.redemption.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
