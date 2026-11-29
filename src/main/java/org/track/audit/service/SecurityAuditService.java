package org.track.audit.service;

import jakarta.enterprise.context.ApplicationScoped;

/** Boundary for recording logins, role changes, device registration, and model deployment. */
@ApplicationScoped
public class SecurityAuditService {

    public void record(String eventType, String targetReference) {
        // TODO: Capture the authenticated actor and UTC timestamp, redact sensitive metadata, then persist the audit event.
        throw new UnsupportedOperationException("Security auditing is a scaffold");
    }
}
