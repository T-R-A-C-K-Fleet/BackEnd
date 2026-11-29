package org.track.maintenance.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.maintenance.entity.ServiceProvider;
import org.track.maintenance.repository.ServiceProviderRepository;

import java.util.List;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class ServiceProviderService {
    @Inject
    ServiceProviderRepository serviceProviderRepository;

    public List<ServiceProvider> getAllProviders() {
        throw new UnsupportedOperationException("Stub");
    }

    public ServiceProvider createProvider(ServiceProvider provider) {
        throw new UnsupportedOperationException("Stub");
    }

    public ServiceProvider updateProvider(ServiceProvider provider) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteProvider(Integer id) {
        throw new UnsupportedOperationException("Stub");
    }
}
