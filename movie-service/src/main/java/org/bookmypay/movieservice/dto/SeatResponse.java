package org.bookmypay.movieservice.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class SeatResponse {


    private String seatNumber;

    private SeatStatus status;

}