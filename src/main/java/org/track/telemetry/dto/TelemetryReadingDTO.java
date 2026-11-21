package org.track.telemetry.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TelemetryReadingDTO {
    private Instant ts;
    private Integer vehicleId;
    private String pid;
    private Double value;
    private String pidName;
    private String unit;
}
