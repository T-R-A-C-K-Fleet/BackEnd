package org.track.maintenance.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.maintenance.entity.ServiceType;
import org.track.maintenance.repository.ServiceTypeRepository;

import java.util.List;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class ServiceTypeService {
    @Inject
    ServiceTypeRepository serviceTypeRepository;

    public List<ServiceType> getAllServiceTypes() {
        throw new UnsupportedOperationException("Stub");
    }

    public ServiceType createServiceType(ServiceType serviceType) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteServiceType(String serviceType) {
        throw new UnsupportedOperationException("Stub");
    }
}
