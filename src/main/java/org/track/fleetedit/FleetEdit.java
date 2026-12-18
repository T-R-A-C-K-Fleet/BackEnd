package org.track.fleetedit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fleet_demo_edits")
public class FleetEdit {
    @Id
    @Column(name = "truck_id")
    public String truckId;
    public String device;
    public String driver;
}
