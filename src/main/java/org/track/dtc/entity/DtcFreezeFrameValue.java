package org.track.dtc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.telemetry.entity.PidDefinition;

import java.io.Serializable;

@Entity
@Table(name = "dtc_freeze_frame_values")
@Getter
@Setter
@NoArgsConstructor
@IdClass(DtcFreezeFrameValue.DtcFreezeFrameValueId.class)
public class DtcFreezeFrameValue {

    @Id
    @Column(name = "event_id")
    private Long eventId;

    @Id
    private String pid;

    @ManyToOne
    @JoinColumn(name = "event_id", insertable = false, updatable = false)
    private DtcEvent event;

    @ManyToOne
    @JoinColumn(name = "pid", insertable = false, updatable = false)
    private PidDefinition pidDefinition;

    @Column(nullable = false)
    private Double value;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DtcFreezeFrameValueId implements Serializable {
        private Long eventId;
        private String pid;
    }
}
