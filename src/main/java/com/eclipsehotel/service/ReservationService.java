package com.eclipsehotel.service;

import com.eclipsehotel.entity.Reservation;
import com.eclipsehotel.enums.ReservationStatus;
import com.eclipsehotel.repository.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    private final ReservationRepository repository;
    private final Logger logger = LoggerFactory.getLogger(ReservationService.class);

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    @Cacheable("reservations")
    public List<Reservation> findAll() {
        logger.debug("Fetching reservations");
        return repository.findAll();
    }

    @Cacheable(value = "reservations", key = "#id")
    public Optional<Reservation> findById(Long id) {
        logger.debug("Fetching reservation {}", id);
        return repository.findById(id);
    }

    @CacheEvict(value = "reservations", allEntries = true)
    public Reservation save(Reservation reservation) {
        logger.debug("Saving reservation for customer {} room {}", reservation.getCustomer(), reservation.getRoom());
        return repository.save(reservation);
    }

    @CacheEvict(value = "reservations", allEntries = true)
    public void delete(Long id) {
        logger.debug("Deleting reservation {}", id);
        repository.deleteById(id);
    }

    public List<Reservation> findBetween(LocalDate start, LocalDate end) {
        logger.debug("Searching reservations between {} and {}", start, end);
        return repository.findBetween(start, end);
    }

    public List<Reservation> findOccupied() {
        logger.debug("Searching occupied rooms");
        List<ReservationStatus> active = Arrays.asList(ReservationStatus.IN_USE, ReservationStatus.SCHEDULED);
        return repository.findOccupied(active, LocalDate.now());
    }

    public Reservation openReservation(Reservation reservation) {
        if (reservation.getStatus() == null) {
            reservation.setStatus(ReservationStatus.SCHEDULED);
        }
        logger.debug("Opening reservation for customer {}", reservation.getCustomer());
        return save(reservation);
    }

    public Reservation closeReservation(Long id, ReservationStatus finalStatus) {
        Optional<Reservation> opt = repository.findById(id);
        if (!opt.isPresent()) {
            throw new IllegalArgumentException("Reservation not found: " + id);
        }
        Reservation r = opt.get();
        // final statuses: ABSENCE, FINISHED, CANCELED -> cannot move from final to other
        if (r.getStatus() == ReservationStatus.ABSENCE || r.getStatus() == ReservationStatus.FINISHED || r.getStatus() == ReservationStatus.CANCELED) {
            throw new IllegalStateException("Reservation already in final state: " + r.getStatus());
        }
        r.setStatus(finalStatus);
        logger.debug("Closing reservation {} to {}", id, finalStatus);
        return save(r);
    }
}
