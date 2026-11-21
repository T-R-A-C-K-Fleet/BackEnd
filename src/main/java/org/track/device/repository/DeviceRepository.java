package org.track.device.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.device.entity.Device;

import java.util.Optional;

@ApplicationScoped
public class DeviceRepository implements PanacheRepository<Device> {

    public Optional<Device> findBySerial(String serial) {
        return find("serial", serial).firstResultOptional();
    }

    public Optional<Device> findByVehicleId(Integer vehicleId) {
        return find("vehicle.id", vehicleId).firstResultOptional();
    }
}
