package org.track.maintenance.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.entity.MaintenanceTask;

/** Persistence adapter scaffold for planned maintenance work. */
@ApplicationScoped
public class MaintenanceTaskRepository implements PanacheRepository<MaintenanceTask> {
}
