package org.bookmypay.movieservice.dto;



import lombok.Data;

@Data
public class BookingRequest {

    private Long movieId;

    private Integer seatCount;

}