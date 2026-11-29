package org.track.reporting.dto;

import java.time.Instant;

/** Contract for fleet usage, fault, or maintenance report requests (FR-FM-10). */
public record ReportRequestDTO(Integer fleetId, String reportType, Instant from, Instant to, String format) {
}
