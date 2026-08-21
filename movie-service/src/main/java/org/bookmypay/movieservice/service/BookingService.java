//package org.bookmypay.movieservice.service;
//

//
//import lombok.RequiredArgsConstructor;
//
//
//import org.bookmypay.commonsecurity.context.UserContext;
//import org.bookmypay.commonsecurity.context.UserContextHolder;
//import org.bookmypay.movieservice.dto.BookingRequest;
//
//import org.bookmypay.movieservice.entity.Booking;
//import org.bookmypay.movieservice.entity.BookingStatus;
//import org.bookmypay.movieservice.entity.Movie;
//
//import org.bookmypay.movieservice.exception.BookingConflictException;
//import org.bookmypay.movieservice.repository.BookingRepository;
//import org.bookmypay.movieservice.repository.MovieRepository;
//
//import org.springframework.orm.ObjectOptimisticLockingFailureException;
//import org.springframework.stereotype.Service;
//
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//
//
////---------------this old approach..because we are not using redis here.....
//@Service
//@RequiredArgsConstructor
//public class BookingService {
//
//    private final MovieRepository movieRepository;
//
//    private final BookingRepository bookingRepository;
//
//    //---already optimistic is happening
//    @Transactional
//    public Booking confirmBooking(
//            BookingRequest request
//    ){
//
//        UserContext user =
//                UserContextHolder.get();
//
//        Movie movie =
//                movieRepository.findById(request.getMovieId())
//                        .orElseThrow(() ->
//                                new RuntimeException("Movie not found"));
//
//        if(movie.getAvailableSeats() < request.getSeatCount()){
//
//            throw new RuntimeException(
//                    "Seats not available"
//            );
//        }
//
//        movie.setAvailableSeats(
//
//                movie.getAvailableSeats()
//                        - request.getSeatCount()
//
//        );
//
//        movieRepository.save(movie);
//
//        Booking booking =
//                Booking.builder()
//
//                        .movieId(movie.getId())
//
//                        .userId(user.getUserId())
//
//                        .seatCount(request.getSeatCount())
//
//                        .bookingTime(LocalDateTime.now())
//
//                        .status(BookingStatus.BOOKED)
//
//                        .build();
//
//        try {
//
//           return bookingRepository.save(booking);
//
//        }
//        catch(ObjectOptimisticLockingFailureException ex){
//
//            throw new BookingConflictException(
//                    "Someone booked the seats before you. Please refresh and try again."
//            );
//
//        }
//
//    }
//
//
//    //-----------this is for testing optimistic lock-------(internal of optimistic)
//    //-----------otherwise we dont need this above method is a optimistic program
//    @Transactional
//    public void OptimisticBookMovie(BookingRequest request) {
//
//        Movie movie = movieRepository.findById(request.getMovieId())
//                .orElseThrow(() -> new RuntimeException("Movie not found"));
//
//        System.out.println("--------------------------------");
//        System.out.println("Thread : " + Thread.currentThread().getName());
//        System.out.println("Seats Before : " + movie.getAvailableSeats());
//        System.out.println("Version : " + movie.getVersion());
//
//        try {
//            //---this sleep only for testing....
//            Thread.sleep(5000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        if (movie.getAvailableSeats() < request.getSeatCount()) {
//            throw new RuntimeException("Not enough seats");
//        }
//
//        movie.setAvailableSeats(
//                movie.getAvailableSeats() - request.getSeatCount()
//        );
//
//        movieRepository.save(movie);
//
//        System.out.println("Booking Successful");
//        System.out.println("--------------------------------");
//    }
//
//}