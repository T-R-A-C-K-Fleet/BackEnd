package org.track.prediction.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.prediction.entity.AnomalyPrediction;

/** Persistence adapter scaffold for anomaly predictions. */
@ApplicationScoped
public class AnomalyPredictionRepository implements PanacheRepository<AnomalyPrediction> {
}
