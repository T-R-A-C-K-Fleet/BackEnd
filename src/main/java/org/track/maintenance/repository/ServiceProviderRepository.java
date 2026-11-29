package org.track.maintenance.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.entity.ServiceProvider;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class ServiceProviderRepository implements PanacheRepository<ServiceProvider> {
}
