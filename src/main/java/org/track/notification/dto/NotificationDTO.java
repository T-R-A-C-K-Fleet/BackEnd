package org.track.notification.dto;

import java.time.Instant;

/** Structural API representation of a notification-delivery attempt. */
public record NotificationDTO(Long id, Long alertId, Integer recipientUserId, String deliveryChannel,
                              String status, Instant createdAt, Instant deliveredAt) {
}
