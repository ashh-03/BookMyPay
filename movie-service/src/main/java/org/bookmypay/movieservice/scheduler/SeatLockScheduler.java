package org.bookmypay.movieservice.scheduler;

import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.controller.SeatStatus;
import org.bookmypay.movieservice.entity.Seat;
import org.bookmypay.movieservice.repository.SeatRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SeatLockScheduler {


    private final SeatRepository seatRepository;



    @Scheduled(
            fixedRate = 60000
    )
    public void releaseExpiredSeats(){


        LocalDateTime expiryTime =
                LocalDateTime.now()
                        .minusMinutes(5);



        List<Seat> seats =
                seatRepository
                        .findByStatusAndLockedAtBefore(
                                SeatStatus.LOCKED,
                                expiryTime
                        );



        for(Seat seat : seats){


            seat.setStatus(
                    SeatStatus.AVAILABLE
            );


//            seat.setLockedBy(null);


            seat.setLockedAt(null);


        }


        seatRepository.saveAll(seats);


    }


}