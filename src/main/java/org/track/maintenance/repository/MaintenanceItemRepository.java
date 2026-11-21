package org.track.maintenance.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.entity.MaintenanceItem;

import java.util.List;

@ApplicationScoped
public class MaintenanceItemRepository implements PanacheRepository<MaintenanceItem> {

    public List<MaintenanceItem> findByRecordId(Long recordId) {
        return find("record.id", recordId).list();
    }
}
