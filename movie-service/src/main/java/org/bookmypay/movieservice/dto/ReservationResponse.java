package org.bookmypay.movieservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ReservationResponse {

    private String reservationId;

    private String message;

}