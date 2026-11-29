package org.track.telemetry.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.telemetry.entity.PidDefinition;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class PidDefinitionRepository implements PanacheRepository<PidDefinition> {
}
