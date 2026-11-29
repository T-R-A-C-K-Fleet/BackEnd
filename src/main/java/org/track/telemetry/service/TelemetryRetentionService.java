package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;

/** Scheduled-maintenance seam for NFR-DATA-01 raw and aggregate telemetry retention. */
@ApplicationScoped
public class TelemetryRetentionService {

    public void applyRetentionPolicy() {
        // TODO: Aggregate eligible raw telemetry by minute and hour before deleting only raw records older than 90 days.
        throw new UnsupportedOperationException("Telemetry retention is a scaffold");
    }
}
