package org.track.telemetry.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TelemetryRequestDTO {
    private Integer vehicleId;
    private Instant timestamp;
    private List<ReadingData> readings;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReadingData {
        private String pid;
        private Double value;
    }
}
