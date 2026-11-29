package org.track.audit.dto;

import java.time.Instant;

/** Structural representation of an auditable security event. */
public record SecurityAuditEventDTO(Long id, Integer actorUserId, String eventType, Instant occurredAt,
                                    String targetReference, String metadata) {
}
