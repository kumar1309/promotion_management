package com.cts.promoengine.module8.notification.repository;

import com.cts.promoengine.common.enums.NotificationStatus;
import com.cts.promoengine.module8.notification.entity.Notification;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByTargetUserIdOrderByCreatedAtDesc(Long targetUserId);
    List<Notification> findByTargetUserIdAndStatus(Long targetUserId, NotificationStatus status);
}
