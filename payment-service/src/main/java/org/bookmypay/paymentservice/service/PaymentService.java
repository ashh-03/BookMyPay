package org.bookmypay.paymentservice.service;


import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.bookmypay.commonevents.event.PaymentFailedEvent;
import org.bookmypay.commonevents.events.PaymentCompletedEvent;
import org.bookmypay.commonevents.events.PaymentRefundRequiredEvent;
import org.bookmypay.commonevents.events.ReservationCreatedEvent;
import org.bookmypay.paymentservice.dto.PaymentRequest;
import org.bookmypay.paymentservice.entity.*;
import org.bookmypay.paymentservice.repository.PaymentRepository;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.UUID;


@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {


    private final PaymentRepository repository;

    private final KafkaTemplate<String, PaymentCompletedEvent>
            successKafkaTemplate;
    private final KafkaTemplate<String, PaymentFailedEvent>
            failureKafkaTemplate;


    public Payment createPayment(
            Long userId,
            PaymentRequest request
    ){


        Payment payment =
                Payment.builder()

                        .userId(userId)

                        .amount(request.getAmount())

                        .status(
                                PaymentStatus.SUCCESS
                        )
                        .paymentMethod(
                                request.getPaymentMethod()
                        )

                        .createdAt(
                                LocalDateTime.now()
                        )

                        .build();



        return repository.save(payment);


    }




    public void processPayment(
            ReservationCreatedEvent event
    ) {

        log.info(
                "Processing payment for reservation {}",
                event.getReservationId()
        );


        String paymentId =
                UUID.randomUUID().toString();


        // For now we are simulating payment success
        boolean paymentSuccessful = true;


        if (paymentSuccessful) {

            PaymentCompletedEvent paymentEvent =

                    PaymentCompletedEvent.builder()

                            .paymentId(paymentId)

                            .reservationId(
                                    event.getReservationId()
                            )

                            .userId(
                                    event.getUserId()
                            )

                            .amount(500.0)

                            .build();


            successKafkaTemplate.send(
                    "payment-success",
                    paymentEvent
            );

        } else {

            PaymentFailedEvent paymentEvent =

                    PaymentFailedEvent.builder()

                            .paymentId(paymentId)

                            .reservationId(
                                    event.getReservationId()
                            )

                            .userId(
                                    event.getUserId()
                            )

                            .amount(500.0)

                            .reason(
                                    "Payment failed"
                            )

                            .build();


            failureKafkaTemplate.send(
                    "payment-failed",
                    paymentEvent
            );
        }
    }


    public void refund(
            PaymentRefundRequiredEvent event
    ) {

        log.info(
                "Refunding payment {} for reservation {}. Amount: {}",
                event.getPaymentId(),
                event.getReservationId(),
                event.getAmount()
        );

    }



}