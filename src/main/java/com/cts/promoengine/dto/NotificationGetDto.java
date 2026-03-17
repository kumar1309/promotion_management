package com.cts.promoengine.dto;

import com.cts.promoengine.enums.NotificationStatus;
import com.cts.promoengine.enums.ReferenceType;
import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationGetDto {
    private Long notificationId;
    private String message;
    private NotificationStatus status;
    private ReferenceType category;
    private Long createdBy;
    private Long targetUserId;
    private LocalDateTime createdAt;
}
