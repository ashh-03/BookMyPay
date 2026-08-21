package org.bookmypay.movieservice.repository;

import org.bookmypay.movieservice.entity.Reservation;
import org.bookmypay.movieservice.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, String> {

    List<Reservation>
    findByStatusAndExpiresAtBefore(
            ReservationStatus status,
            LocalDateTime time
    );;
}