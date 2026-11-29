package org.track.dtc.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.dtc.entity.DtcFreezeFrameValue;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class DtcFreezeFrameValueRepository implements PanacheRepository<DtcFreezeFrameValue> {
}
