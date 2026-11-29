package org.track.device.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.device.entity.FirmwareVersion;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class FirmwareVersionRepository implements PanacheRepository<FirmwareVersion> {
}
