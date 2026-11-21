package org.track.prediction.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.prediction.entity.RulPrediction;
import org.track.prediction.repository.RulPredictionRepository;

import java.util.List;

@ApplicationScoped
public class PredictionService {

    @Inject
    RulPredictionRepository rulPredictionRepository;

    public List<RulPrediction> getAllPredictions() {
        return rulPredictionRepository.listAll();
    }

    public List<RulPrediction> getPredictionsByVehicle(Integer vehicleId) {
        return rulPredictionRepository.findByVehicleIdOrderByTsDesc(vehicleId);
    }

    @Transactional
    public RulPrediction savePrediction(RulPrediction prediction) {
        rulPredictionRepository.persist(prediction);
        return prediction;
    }
}
