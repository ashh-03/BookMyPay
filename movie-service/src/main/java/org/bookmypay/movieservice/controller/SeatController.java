package org.bookmypay.movieservice.controller;




import lombok.RequiredArgsConstructor;

import org.bookmypay.movieservice.dto.SeatLockRequest;


import org.bookmypay.movieservice.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/movies/seats")
@RequiredArgsConstructor
public class SeatController {



    private final SeatService seatService;



    @PostMapping("/lock")
    public ResponseEntity<String> reserveSeats(
            @RequestBody SeatLockRequest request
    ){


        seatService.reserveSeats(
                request
        );


        return ResponseEntity.ok(
                "Seats locked successfully for 5 minutes"
        );

    }

}