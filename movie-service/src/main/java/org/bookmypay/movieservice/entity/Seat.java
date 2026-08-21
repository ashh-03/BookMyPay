package org.bookmypay.movieservice.entity;




import jakarta.persistence.*;
import lombok.*;
import org.bookmypay.movieservice.controller.SeatStatus;

import java.time.LocalDateTime;


@Entity
@Table(name="seats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {


    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;



    private String seatNumber;



    @Enumerated(EnumType.STRING)
    private SeatStatus status;


//---removed because reservation already knows who locked it....userId
//    private Long lockedBy;



    private LocalDateTime lockedAt;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="movie_id")
    private Movie movie;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="reservation_id")
    private Reservation reservation;


}