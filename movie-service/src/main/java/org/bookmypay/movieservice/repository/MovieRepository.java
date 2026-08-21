package org.bookmypay.movieservice.repository;



import jakarta.persistence.LockModeType;
import org.bookmypay.movieservice.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MovieRepository
        extends JpaRepository<Movie, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)

    @Query("""
            select m
            from Movie m
            where m.id=:id
            """)
    Optional<Movie> findMovieForUpdate(Long id);
}