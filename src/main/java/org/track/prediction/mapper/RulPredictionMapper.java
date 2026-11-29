package org.track.prediction.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.prediction.dto.RulPredictionDTO;
import org.track.prediction.entity.RulPrediction;

/** Mapper contract for prediction data returned by the model-serving boundary. */
public interface RulPredictionMapper extends EntityMapper<RulPrediction, RulPredictionDTO> {
}
