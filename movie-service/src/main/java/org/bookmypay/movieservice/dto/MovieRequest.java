package org.bookmypay.movieservice.dto;


import lombok.Data;

@Data
public class MovieRequest {

    private String title;

    private String genre;

    private Integer duration;

    private Double ticketPrice;

    private Integer availableSeats;

}