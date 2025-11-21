package com.eclipsehotel.controller;

import com.eclipsehotel.entity.Reservation;
import com.eclipsehotel.enums.ReservationStatus;
import com.eclipsehotel.service.ReservationService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> get(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Reservation> open(@RequestBody Reservation reservation) {
        Reservation opened = service.openReservation(reservation);
        return ResponseEntity.ok(opened);
    }

    @PostMapping("/{id}/close")
    public ResponseEntity<Reservation> close(@PathVariable Long id, @RequestParam ReservationStatus status) {
        Reservation closed = service.closeReservation(id, status);
        return ResponseEntity.ok(closed);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Reservation>> between(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return ResponseEntity.ok(service.findBetween(start, end));
    }

    @GetMapping("/occupied")
    public ResponseEntity<List<Reservation>> occupied() {
        return ResponseEntity.ok(service.findOccupied());
    }
}
