package org.track.prediction.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.prediction.dto.AnomalyPredictionDTO;
import org.track.prediction.entity.AnomalyPrediction;

/** Mapper contract. Model-version and vehicle references must be resolved by the implementation. */
public interface AnomalyPredictionMapper extends EntityMapper<AnomalyPrediction, AnomalyPredictionDTO> {
}
