package com.eclipsehotel.repository;

import com.eclipsehotel.entity.Reservation;
import com.eclipsehotel.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("select r from Reservation r where r.checkIn <= :end and r.checkOut >= :start")
    List<Reservation> findBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("select r from Reservation r where r.status = :status and r.checkIn <= :today and r.checkOut >= :today")
    List<Reservation> findByStatusAndOccupied(@Param("status") ReservationStatus status, @Param("today") LocalDate today);

    @Query("select r from Reservation r where r.status in :activeStatuses and r.checkIn <= :today and r.checkOut >= :today")
    List<Reservation> findOccupied(@Param("activeStatuses") List<ReservationStatus> activeStatuses, @Param("today") LocalDate today);
}
