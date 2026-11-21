package org.track.device.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.device.entity.Device;
import org.track.device.repository.DeviceRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class DeviceService {

    @Inject
    DeviceRepository deviceRepository;

    public List<Device> getAllDevices() {
        return deviceRepository.listAll();
    }

    public Optional<Device> getDeviceById(Integer id) {
        return deviceRepository.findByIdOptional(id);
    }

    public Optional<Device> getDeviceBySerial(String serial) {
        return deviceRepository.findBySerial(serial);
    }

    public Optional<Device> getDeviceByVehicle(Integer vehicleId) {
        return deviceRepository.findByVehicleId(vehicleId);
    }

    @Transactional
    public Device createDevice(Device device) {
        deviceRepository.persist(device);
        return device;
    }

    @Transactional
    public Device updateDevice(Device device) {
        return deviceRepository.getEntityManager().merge(device);
    }

    @Transactional
    public boolean deleteDevice(Integer id) {
        return deviceRepository.deleteById(id);
    }
}
