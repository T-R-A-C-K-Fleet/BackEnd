package org.track.dtc.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.dtc.entity.DtcEvent;
import org.track.dtc.repository.DtcEventRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class DtcService {

    @Inject
    DtcEventRepository dtcEventRepository;

    public List<DtcEvent> getAllEvents() {
        return dtcEventRepository.listAll();
    }

    public Optional<DtcEvent> getEventById(Long id) {
        return dtcEventRepository.findByIdOptional(id);
    }

    public List<DtcEvent> getEventsByVehicle(Integer vehicleId) {
        return dtcEventRepository.findByVehicleIdOrderByTsDesc(vehicleId);
    }

    @Transactional
    public DtcEvent createEvent(DtcEvent event) {
        dtcEventRepository.persist(event);
        return event;
    }

    @Transactional
    public DtcEvent updateEvent(DtcEvent event) {
        return dtcEventRepository.getEntityManager().merge(event);
    }

    @Transactional
    public boolean deleteEvent(Long id) {
        return dtcEventRepository.deleteById(id);
    }
}
