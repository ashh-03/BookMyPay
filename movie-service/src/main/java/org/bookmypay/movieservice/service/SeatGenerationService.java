package org.bookmypay.movieservice.service;

import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.controller.SeatStatus;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.entity.Seat;
import org.bookmypay.movieservice.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatGenerationService {


    private final SeatRepository seatRepository;


    public void generateSeats(Movie movie) {


        List<Seat> seats = new ArrayList<>();


        for(char row='A'; row<='J'; row++){


            for(int number=1; number<=10; number++){


                Seat seat =
                        Seat.builder()

                                .seatNumber(
                                        row + String.valueOf(number)
                                )

                                .status(
                                        SeatStatus.AVAILABLE
                                )

                                .movie(movie)

                                .build();


                seats.add(seat);

            }

        }


        seatRepository.saveAll(seats);

    }

}