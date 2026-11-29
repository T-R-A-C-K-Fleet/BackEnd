package org.track.audit.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.audit.entity.SecurityAuditEvent;

/** Persistence adapter scaffold for security audit events. */
@ApplicationScoped
public class SecurityAuditEventRepository implements PanacheRepository<SecurityAuditEvent> {
}
