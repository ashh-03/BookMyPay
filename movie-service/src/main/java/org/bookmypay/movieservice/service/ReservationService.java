package org.bookmypay.movieservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.bookmypay.commonevents.events.ReservationCreatedEvent;
import org.bookmypay.movieservice.controller.SeatStatus;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.entity.Reservation;
import org.bookmypay.movieservice.entity.ReservationStatus;
import org.bookmypay.movieservice.entity.Seat;
import org.bookmypay.movieservice.repository.ReservationRepository;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReservationService {



    private final ReservationRepository reservationRepository;

    private final KafkaTemplate<String, ReservationCreatedEvent> kafkaTemplate;



    public Reservation createReservation(

            Movie movie,

            Long userId ,
            String token ,
            List<String> seatNumbers

    ){



        Reservation reservation =

                Reservation.builder()

                        .reservationId(

                                UUID.randomUUID().toString()

                        )

                        .movie(movie)

                        .userId(userId)
                        .lockToken(token)

                        .reservedAt(
                                LocalDateTime.now()
                        )

                        .expiresAt(

                                LocalDateTime.now()

                                        .plusMinutes(5)

                        )

                        .status(

                                ReservationStatus.PENDING

                        )

                        .build();



        Reservation savedReservation =
                reservationRepository.save(reservation);

//------------kafka event creating....
        ReservationCreatedEvent event =

                ReservationCreatedEvent.builder()

                        .reservationId(
                                savedReservation.getReservationId()
                        )

                        .movieId(
                                movie.getId()
                        )

                        .userId(
                                userId
                        )

                        .seatNumbers(

                              seatNumbers

                        )

                        .build();


        kafkaTemplate.send(

                "reservation-created",

                event

        );

        return savedReservation;
    }



    @Transactional
    public void confirmReservation(
            String reservationId
    ) {

        Reservation reservation =
                reservationRepository
                        .findById(reservationId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Reservation not found"
                                )
                        );
// Reservation is no longer active
        if (reservation.getStatus()
                != ReservationStatus.PENDING) {

            return;
        }



        reservation.setStatus(
                ReservationStatus.CONFIRMED
        );


        for (Seat seat : reservation.getSeats()) {

            seat.setStatus(
                    SeatStatus.BOOKED
            );

            seat.setLockedAt(null);
        }


        reservationRepository.save(
                reservation
        );
    }

}