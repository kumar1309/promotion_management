package com.cts.promoengine.module8.notification.service;

import com.cts.promoengine.common.enums.NotificationStatus;
import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.common.enums.Role;
import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module1.identity.entity.InternalUser;
import com.cts.promoengine.module1.identity.repository.InternalUserRepository;
import com.cts.promoengine.module8.notification.entity.Notification;
import com.cts.promoengine.module8.notification.repository.NotificationRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final InternalUserRepository internalUserRepository;

    public void notifyStoreManagers(String message, ReferenceType referenceType, Long createdBy) {
        List<InternalUser> storeManagers = internalUserRepository.findByRole(Role.STORE_MANAGER);
        List<Notification> notifications = new ArrayList<>();
        for (InternalUser manager : storeManagers) {
            Notification notification = new Notification();
            notification.setMessage(message);
            notification.setCategory(referenceType);
            notification.setCreatedBy(createdBy);
            notification.setTargetUserId(manager.getUserId());
            notifications.add(notification);
        }
        notificationRepository.saveAll(notifications);
    }

    public List<Notification> getForUser(Long userId) {
        return notificationRepository.findByTargetUserIdOrderByCreatedAtDesc(userId);
    }

    public Notification markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
        notification.setStatus(NotificationStatus.READ);
        return notificationRepository.save(notification);
    }
}
