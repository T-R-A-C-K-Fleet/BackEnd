package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.telemetry.dto.TelemetryRequestDTO;

/**
 * Orchestration seam for device telemetry ingestion (FR-DATA-02 through FR-DATA-08).
 * It keeps authentication, deduplication, persistence, live-status projection, trip detection,
 * DTC handling, rules, and AI calls out of REST resource classes.
 */
@ApplicationScoped
public class TelemetryIngestionService {

    public void ingest(TelemetryRequestDTO request, String deviceCredential) {
        // TODO: Authenticate an active registered device, reject duplicate readings, persist atomically, then trigger downstream checks.
        throw new UnsupportedOperationException("Telemetry ingestion is a scaffold");
    }
}
