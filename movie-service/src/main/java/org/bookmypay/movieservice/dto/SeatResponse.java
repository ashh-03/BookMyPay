package org.bookmypay.movieservice.dto;

import lombok.Builder;
import lombok.Data;
import org.bookmypay.movieservice.controller.SeatStatus;


@Data
@Builder
public class SeatResponse {


    private String seatNumber;

    private SeatStatus status;

}