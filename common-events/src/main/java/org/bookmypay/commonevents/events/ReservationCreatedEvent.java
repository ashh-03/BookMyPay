package org.bookmypay.commonevents.events;

import lombok.*;


import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
public class ReservationCreatedEvent {


    private String reservationId;


    private Long userId;


    private Long movieId;


    private List<String> seatNumbers;


}
