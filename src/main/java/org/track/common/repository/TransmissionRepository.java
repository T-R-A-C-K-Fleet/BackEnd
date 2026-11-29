package org.track.common.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.common.entity.Transmission;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class TransmissionRepository implements PanacheRepository<Transmission> {
}
