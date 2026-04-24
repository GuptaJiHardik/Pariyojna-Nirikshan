package com.pn.dto.response;
import com.pn.domain.enums.NotificationType;
import java.time.Instant;
public record NotificationResponse(Long id, String title, String message, NotificationType notificationType, Long referenceId, boolean isRead, Instant createdAt) {}
