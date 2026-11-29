package org.track.prediction.service;

import org.track.prediction.dto.AnomalyPredictionDTO;

/**
 * Anti-corruption boundary for the independently deployable model-serving API.
 * The backend must continue rule-based monitoring when this client is unavailable (NFR-REL-05).
 */
public interface ModelServingClient {

    AnomalyPredictionDTO requestAnomalyScore(Integer vehicleId);
}
