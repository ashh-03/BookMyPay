package org.bookmypay.movieservice.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String genre;

    private Integer duration;

    private Double ticketPrice;
//-------------duplicate data seats already has table which tell all information...
//    private Integer availableSeats;

//    @OneToMany(mappedBy = "movie")
//    private List<Seat> seat;

    //---optimistic locking---
    @Version
    private Long version;

}