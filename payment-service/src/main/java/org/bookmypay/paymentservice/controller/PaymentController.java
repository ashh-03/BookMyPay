package org.bookmypay.paymentservice.controller;



import lombok.RequiredArgsConstructor;


//import org.bookmypay.paymentservice.context.UserContext;
//import org.bookmypay.paymentservice.context.UserContextHolder;
import org.bookmypay.commonsecurity.context.UserContext;
import org.bookmypay.commonsecurity.context.UserContextHolder;
import org.bookmypay.paymentservice.dto.PaymentRequest;
import org.bookmypay.paymentservice.entity.Payment;
import org.bookmypay.paymentservice.service.PaymentService;


import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {



    private final PaymentService service;



    @PostMapping
    public Payment pay(
 //-----we are using usercontext---------
//            @RequestHeader("X-User-Id")
//            Long userId,
        @RequestBody PaymentRequest request
    ){

        UserContext user =
                UserContextHolder.get();

        Long userId = user.getUserId();

        return service.createPayment(
                userId,
                request
        );


    }



}