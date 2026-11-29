package org.track.maintenance.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.maintenance.entity.MaintenanceItem;
import org.track.maintenance.repository.MaintenanceItemRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class MaintenanceItemService {
    @Inject
    MaintenanceItemRepository maintenanceItemRepository;

    public List<MaintenanceItem> getItemsByRecord(Long recordId) {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<MaintenanceItem> getItemById(Long id) {
        throw new UnsupportedOperationException("Stub");
    }

    public MaintenanceItem createItem(MaintenanceItem item) {
        throw new UnsupportedOperationException("Stub");
    }

    public MaintenanceItem updateItem(MaintenanceItem item) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteItem(Long id) {
        throw new UnsupportedOperationException("Stub");
    }
}
