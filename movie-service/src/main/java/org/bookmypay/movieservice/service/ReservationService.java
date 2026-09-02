package org.bookmypay.movieservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.bookmypay.commonevents.events.ReservationCreatedEvent;
import org.bookmypay.movieservice.dto.SeatStatus;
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

    private final RedisLockService redisLockService;

    private final KafkaTemplate<String, ReservationCreatedEvent> kafkaTemplate;

    private final OutboxService outboxService;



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



 //---------Instead of calling the kafka directly we will use OUTBOX

        //------------this is  ( topic , value )
//        kafkaTemplate.send(
//
//                "reservation-created",
//
//                event
//
//        );

        //------------OUTBOX----------
        outboxService.saveEvent(

                "ReservationCreated",

                reservation.getReservationId(),

                "reservation-created",

                event
        );

        return savedReservation;
    }



    @Transactional
    public boolean confirmReservation(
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

        //-------------its useful when times up.....
// Reservation is no longer active
        if (reservation.getStatus()
                != ReservationStatus.PENDING) {

            return false;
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

//Actually we dont need this because we used @Transactional it does dirty checking
        reservationRepository.save(
                reservation
        );

        return true;
    }


    //------------------when payments gets failed--------------------
    @Transactional
    public void cancelReservation(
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


        // Don't modify an already completed/expired reservation(if pending then move forward and cancel it otherwise return....)
//        I will cancel this reservation only if it is still in the state where cancellation is allowed.
        if (reservation.getStatus()
                != ReservationStatus.PENDING) {

            return;
        }


        reservation.setStatus(
                ReservationStatus.CANCELLED
        );


        for (Seat seat : reservation.getSeats()) {

            seat.setStatus(
                    SeatStatus.AVAILABLE
            );

            seat.setLockedAt(null);

            seat.setReservation(null);
        }


        reservationRepository.save(
                reservation
        );
    }

}