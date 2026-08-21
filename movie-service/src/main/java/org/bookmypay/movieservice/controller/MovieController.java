package org.bookmypay.movieservice.controller;



import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.dto.MovieRequest;
import org.bookmypay.movieservice.dto.SeatResponse;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.service.MovieService;
import org.bookmypay.movieservice.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService service;
    private final SeatService seatService;

    @PostMapping("/add")
    public Movie addMovie(
            @RequestBody MovieRequest request
    ){
        return service.addMovie(request);
    }

    @GetMapping("/{movieId}/seats")
    public List<SeatResponse> getSeats(

            @PathVariable Long movieId

    ){

        return seatService.getSeats(movieId);

    }



    @GetMapping
    public List<Movie> getMovies(){

        return service.getAllMovies();
    }

    @GetMapping("/{id}")
    public Movie getMovie(
            @PathVariable Long id
    ){
        return service.getMovie(id);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(
            @PathVariable Long id,
            @RequestBody MovieRequest request
    ){
        return service.updateMovie(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(
            @PathVariable Long id
    ){
        service.deleteMovie(id);
    }

}