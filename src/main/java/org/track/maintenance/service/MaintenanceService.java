package org.track.maintenance.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.maintenance.entity.MaintenanceRecord;
import org.track.maintenance.repository.MaintenanceRecordRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MaintenanceService {

    @Inject
    MaintenanceRecordRepository maintenanceRecordRepository;

    public List<MaintenanceRecord> getAllRecords() {
        return maintenanceRecordRepository.listAll();
    }

    public Optional<MaintenanceRecord> getRecordById(Long id) {
        return maintenanceRecordRepository.findByIdOptional(id);
    }

    public List<MaintenanceRecord> getRecordsByVehicle(Integer vehicleId) {
        return maintenanceRecordRepository.findByVehicleIdOrderByPerformedOnDesc(vehicleId);
    }

    @Transactional
    public MaintenanceRecord createRecord(MaintenanceRecord record) {
        maintenanceRecordRepository.persist(record);
        return record;
    }

    @Transactional
    public MaintenanceRecord updateRecord(MaintenanceRecord record) {
        return maintenanceRecordRepository.getEntityManager().merge(record);
    }

    @Transactional
    public boolean deleteRecord(Long id) {
        return maintenanceRecordRepository.deleteById(id);
    }
}
