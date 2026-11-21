package org.track.dtc.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.dtc.entity.DtcEvent;

import java.util.List;

@ApplicationScoped
public class DtcEventRepository implements PanacheRepository<DtcEvent> {

    public List<DtcEvent> findByVehicleIdOrderByTsDesc(Integer vehicleId) {
        return find("vehicle.id = ?1 order by ts desc", vehicleId).list();
    }
}
