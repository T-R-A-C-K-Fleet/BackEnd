package org.track.reporting.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.reporting.dto.ReportRequestDTO;

/** Boundary for independently implemented CSV/PDF reporting. */
@ApplicationScoped
public class ReportExportService {

    public byte[] export(ReportRequestDTO request) {
        // TODO: Authorise the fleet, validate the UTC range and format, then stream a CSV or PDF without loading unbounded data.
        throw new UnsupportedOperationException("Reporting is a scaffold");
    }
}
