package org.track.prediction.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.prediction.entity.RulPrediction;

import java.util.List;

@ApplicationScoped
public class RulPredictionRepository implements PanacheRepository<RulPrediction> {

    public List<RulPrediction> findByVehicleIdOrderByTsDesc(Integer vehicleId) {
        return find("vehicleId = ?1 order by ts desc", vehicleId).list();
    }
}
