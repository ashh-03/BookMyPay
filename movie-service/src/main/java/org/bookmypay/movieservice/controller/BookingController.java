//package org.bookmypay.movieservice.controller;
//-------because we are not using booking service anymore...
//
//import lombok.RequiredArgsConstructor;
//
//import org.bookmypay.movieservice.dto.BookingRequest;
//import org.bookmypay.movieservice.entity.Booking;
//import org.bookmypay.movieservice.service.BookingService;
//
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/movies")
//@RequiredArgsConstructor
//public class BookingController {
//
////    private final BookingService bookingService;
////
////    @PostMapping("/book")
////    public Booking bookMovie(
////            @RequestBody BookingRequest request
////    ) {
////
////        return bookingService.confirmBooking(request);
////
////    }
//
//    //-----------this is for testing optimistic lock---------
////    @PostMapping("/opt-book")
////    public String OptimisticBook(
////            @RequestBody BookingRequest request
////    ) {
////
////        bookingService.OptimisticBookMovie(request);
////
////        return "Booking Successful";
////    }
//
//}