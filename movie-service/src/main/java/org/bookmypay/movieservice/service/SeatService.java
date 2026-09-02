package org.bookmypay.movieservice.service;




import lombok.RequiredArgsConstructor;

import org.bookmypay.movieservice.dto.SeatStatus;
import org.bookmypay.movieservice.dto.ReservationResponse;
import org.bookmypay.movieservice.dto.SeatLockRequest;
import org.bookmypay.movieservice.dto.SeatResponse;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.entity.Reservation;
import org.bookmypay.movieservice.entity.Seat;

import org.bookmypay.movieservice.exception.BookingConflictException;
import org.bookmypay.movieservice.exception.SeatAlreadyBookedException;
import org.bookmypay.movieservice.repository.MovieRepository;
import org.bookmypay.movieservice.repository.SeatRepository;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;


//-----this is an approach here we are using redis
// -----instead of going to database for every request...
@Service
@RequiredArgsConstructor
public class SeatService {



    private final SeatRepository seatRepository;

    private final RedisLockService redisLockService;

    private final ReservationService reservationService;

    private final MovieRepository movieRepository;



    @Transactional
    public ReservationResponse reserveSeats(
            SeatLockRequest request
    ){
//------------use sorted seats
        List<String> sortedSeats =
                request.getSeatNumbers()
                        .stream()
                        .sorted()
                        .toList();


        String lockKey =
                "movie:"
                        + request.getMovieId()
                        + ":"
                        + String.join(
                        ",",
                        sortedSeats
                );

        //-----------or---------------
        //---helper method...
//        String key = LockKeyUtil.movieSeatLock(
//                request.getMovieId(),
//                sortedSeats
//        );


        String lockToken =

                redisLockService.acquireLock(

                        lockKey,
                        Duration.ofMinutes(5)

                );


        if(lockToken == null){

            throw new SeatAlreadyBookedException(
                    "Seats are currently being booked. Please try again."
            );

        }

        Movie movie =
                movieRepository.findById(
                                request.getMovieId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException("Movie not found")
                        );


            List<Seat> seats =
                    seatRepository
                            .findSeatsForUpdate(
                                    movie.getId(),
                                    sortedSeats
                            );



            if (seats.size()
                    !=
                    sortedSeats.size()) {


                throw new RuntimeException(
                        "Invalid seat selection"
                );

            }


            for (Seat seat : seats) {


                if (
                        seat.getStatus()
                                !=
                                SeatStatus.AVAILABLE
                ) {

                    throw new BookingConflictException(
                            "Seat already reserved"
                    );

                }

            }



            for (Seat seat : seats) {


                seat.setStatus(
                        SeatStatus.LOCKED
                );





                seat.setLockedAt(
                        LocalDateTime.now()
                );


            }

            Reservation reservation =

                    reservationService.createReservation(

                           movie,

                            request.getUserId() ,
                            lockToken ,
                            sortedSeats

                    );

            for(Seat seat : seats){

                seat.setReservation(reservation);

            }

//--------------this saveAll is not neccessary because we already using @transactional which does dirty checking......

            seatRepository.saveAll(
                    seats
            );





        return ReservationResponse.builder()

                .reservationId(
                        reservation.getReservationId()
                )

                .message(
                        "Seats reserved successfully."
                )

                .build();


    }

//----------count seat-----------
    @Transactional(readOnly = true)
    public List<SeatResponse> getSeats(
            Long movieId
    ){

        List<Seat> seats =
                seatRepository.findByMovieId(movieId);


        return seats.stream()
                .map(seat ->

                        SeatResponse.builder()

                                .seatNumber(
                                        seat.getSeatNumber()
                                )

                                .status(
                                        seat.getStatus()
                                )

                                .build()

                )
                .toList();

    }

}