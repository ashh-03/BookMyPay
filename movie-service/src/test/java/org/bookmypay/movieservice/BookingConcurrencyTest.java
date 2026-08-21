//package org.bookmypay.movieservice;
//
//import org.bookmypay.movieservice.dto.BookingRequest;
//import org.bookmypay.movieservice.entity.Movie;
//import org.bookmypay.movieservice.repository.MovieRepository;
////import org.bookmypay.movieservice.service.BookingService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.concurrent.CountDownLatch;
//
//@SpringBootTest
//class BookingConcurrencyTest {
//
//    @Autowired
//    BookingService bookingService;
//
//    @Autowired
//    MovieRepository movieRepository;
//
//
//    // CountDownLatch synchronizes multiple threads so they begin execution simultaneously.
//    // This is useful for testing concurrency scenarios
//    // like optimistic locking, race conditions, and thread safety.
//
//
//    @BeforeEach
//    void setup() {
//
//        Movie movie =
//                movieRepository.findById(1L).get();
//
//        movie.setAvailableSeats(5);
//
//        movieRepository.save(movie);
//    }
//
//    @Test
//    void shouldAllowOnlyOneBooking() throws Exception {
//
//        BookingRequest request = new BookingRequest();
//
//        request.setMovieId(1L);
//        request.setSeatCount(5);
//
//
////        in this 1 means One signal is needed.
////        countDown()  everyone can go.
//        CountDownLatch latch = new CountDownLatch(1);
//
//        Thread thread1 = new Thread(() -> {
//
//            try {
//
//                latch.await();
//
//                bookingService.confirmBooking(request);
//
//                System.out.println("Thread 1 : SUCCESS");
//
//            } catch (Exception e) {
//
//                System.out.println("Thread 1 : " + e.getClass().getSimpleName());
//
//            }
//
//        });
//
//        Thread thread2 = new Thread(() -> {
//
//            try {
//
//                latch.await();
//
//                bookingService.confirmBooking(request);
//
//                System.out.println("Thread 2 : SUCCESS");
//
//            } catch (Exception e) {
//
//                System.out.println("Thread 2 : " + e.getClass().getSimpleName());
//
//            }
//
//        });
//
//        thread1.start();
//
//        thread2.start();
//
//        latch.countDown();
//
//        thread1.join();
//
//        thread2.join();
//
//}
//}