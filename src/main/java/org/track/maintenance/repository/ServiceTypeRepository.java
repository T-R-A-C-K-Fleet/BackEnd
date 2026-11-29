package org.track.maintenance.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.entity.ServiceType;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class ServiceTypeRepository implements PanacheRepository<ServiceType> {
}
