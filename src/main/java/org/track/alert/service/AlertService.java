package org.track.alert.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.alert.entity.Alert;
import org.track.alert.repository.AlertRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AlertService {

    @Inject
    AlertRepository alertRepository;

    public List<Alert> getAllAlerts() {
        return alertRepository.listAll();
    }

    public Optional<Alert> getAlertById(Long id) {
        return alertRepository.findByIdOptional(id);
    }

    public List<Alert> getAlertsByVehicle(Integer vehicleId) {
        return alertRepository.findByVehicleIdOrderByCreatedAtDesc(vehicleId);
    }

    public List<Alert> getAlertsByStatus(String status) {
        return alertRepository.findByStatusOrderByCreatedAtDesc(status);
    }

    @Transactional
    public Alert createAlert(Alert alert) {
        alertRepository.persist(alert);
        return alert;
    }

    @Transactional
    public Alert updateAlert(Alert alert) {
        return alertRepository.getEntityManager().merge(alert);
    }

    @Transactional
    public boolean deleteAlert(Long id) {
        return alertRepository.deleteById(id);
    }
}
