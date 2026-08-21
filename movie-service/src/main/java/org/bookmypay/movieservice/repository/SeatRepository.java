package org.bookmypay.movieservice.repository;



import jakarta.persistence.LockModeType;
import org.bookmypay.movieservice.controller.SeatStatus;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.entity.Seat;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDateTime;
import java.util.List;


public interface SeatRepository
        extends JpaRepository<Seat,Long> {



    List<Seat> findByMovieId(
            Long movieId
    );



    List<Seat> findByMovieIdAndStatus(
            Long movieId,
            SeatStatus status
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Seat> findByMovieIdAndSeatNumberIn(
            Long movieId,
            List<String> seatNumbers
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT s
    FROM Seat s
    WHERE s.movie.id = :movieId
    AND s.seatNumber IN :seatNumbers
""")
    List<Seat> findSeatsForUpdate(
            @Param("movieId") Long movieId,
            @Param("seatNumbers") List<String> seatNumbers
    );



    List<Seat> findByStatusAndLockedAtBefore(
            SeatStatus status,
            LocalDateTime time
    );

}