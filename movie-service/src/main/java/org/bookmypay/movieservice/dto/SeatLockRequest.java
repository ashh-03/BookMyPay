package org.bookmypay.movieservice.dto;




import lombok.Data;

import java.util.List;


@Data
public class SeatLockRequest {


    private Long movieId;


    private List<String> seatNumbers;


    private Long userId;


}