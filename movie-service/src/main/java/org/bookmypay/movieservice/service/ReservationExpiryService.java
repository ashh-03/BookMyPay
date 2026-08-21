package org.bookmypay.movieservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.controller.SeatStatus;
import org.bookmypay.movieservice.entity.Reservation;
import org.bookmypay.movieservice.entity.ReservationStatus;
import org.bookmypay.movieservice.entity.Seat;
import org.bookmypay.movieservice.exception.BookingConflictException;
import org.bookmypay.movieservice.repository.ReservationRepository;
import org.bookmypay.movieservice.repository.SeatRepository;
import org.bookmypay.movieservice.util.LockKeyUtil;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationExpiryService {


    private final ReservationRepository reservationRepository;

    private final SeatRepository seatRepository;

    private final RedisLockService redisLockService;




    @Scheduled(fixedRate = 60000)
    @Transactional
    public void expireReservations(){


        List<Reservation> expiredReservations =
                reservationRepository
                        .findByStatusAndExpiresAtBefore(
                                ReservationStatus.PENDING,
                                LocalDateTime.now()
                        );




        for(Reservation reservation : expiredReservations) {


            reservation.setStatus(
                    ReservationStatus.EXPIRED
            );


            for (Seat seat : reservation.getSeats()) {


                seat.setStatus(
                        SeatStatus.AVAILABLE
                );

                seat.setLockedAt(null);

            }


            seatRepository.saveAll(
                    reservation.getSeats()
            );


            List<String> sortedSeats =
                    reservation.getSeats()
                            .stream()
                            .map(Seat::getSeatNumber)
                            .sorted()
                            .toList();

            //-----better to use helper method...
            String lockKey =
                    "movie:"
                            + reservation.getMovie().getId()
                            + ":"
                            + String.join(
                            ",",
                            sortedSeats);
            //---helper method...
//            String key = LockKeyUtil.movieSeatLock(
//                    reservation.getMovie().getId(),
//                  sortedSeats
//            );

            redisLockService.releaseLock(lockKey, reservation.getLockToken());
            //-----using redission....
            //---method 1 using RedisLockService
//            RLock lock =
//                    redisLockService.acquireLock(
//                            lockKey,
//                            Duration.ofSeconds(30)
//                    );
//                redisLockService.releaseLock(lock);

            //method 2...without using RedisLockService...

//            RLock lock =
//                    redissonClient.getLock(lockKey);
//            boolean acquired =
//                    lock.tryLock(
//                            5,
//                            30,
//                            TimeUnit.SECONDS
//                    );
//                if(lock.isHeldByCurrentThread()){
//                    lock.unlock();
//                }


        }

        reservationRepository.saveAll(
                expiredReservations
        );



    }

}