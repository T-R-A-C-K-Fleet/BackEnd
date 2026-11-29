package org.track.vehiclehealth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "vehicle_tire_snapshots")
@Getter
@Setter
@NoArgsConstructor
@IdClass(VehicleTireSnapshot.VehicleTireSnapshotId.class)
public class VehicleTireSnapshot {

    @Id
    @Column(name = "snapshot_id")
    private Long snapshotId;

    @Id
    @Column(name = "wheel_position")
    private String wheelPosition;

    @ManyToOne
    @JoinColumn(name = "snapshot_id", insertable = false, updatable = false)
    private VehicleHealthSnapshot snapshot;

    @Column(name = "pressure_psi", nullable = false)
    private Float pressurePsi;

    @Column(name = "tread_depth_mm")
    private Float treadDepthMm;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class VehicleTireSnapshotId implements Serializable {
        private Long snapshotId;
        private String wheelPosition;
    }
}
