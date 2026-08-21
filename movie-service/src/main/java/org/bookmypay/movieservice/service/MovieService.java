package org.bookmypay.movieservice.service;



import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.dto.MovieRequest;
import org.bookmypay.movieservice.entity.Movie;
import org.bookmypay.movieservice.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    private final SeatGenerationService seatGenerationService;

    public Movie addMovie(MovieRequest request){

        Movie movie =
                Movie.builder()
                        .title(request.getTitle())
                        .genre(request.getGenre())
                        .duration(request.getDuration())
                        .ticketPrice(request.getTicketPrice())
//                        .availableSeats(request.getAvailableSeats())
                        .build();

        Movie savedMovie = movieRepository.save(movie);
        seatGenerationService.generateSeats(savedMovie);
        return savedMovie;
    }

    public List<Movie> getAllMovies(){

        return movieRepository.findAll();
    }

    public Movie getMovie(Long id){

        return movieRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Movie not found"));
    }

    public Movie updateMovie(
            Long id,
            MovieRequest request
    ){

        Movie movie = getMovie(id);

        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setDuration(request.getDuration());
        movie.setTicketPrice(request.getTicketPrice());
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id){

        movieRepository.deleteById(id);
    }

}