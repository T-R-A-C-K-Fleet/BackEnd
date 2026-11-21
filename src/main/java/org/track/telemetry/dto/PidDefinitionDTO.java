package org.track.telemetry.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PidDefinitionDTO {
    private String pid;
    private String name;
    private String unit;
}
