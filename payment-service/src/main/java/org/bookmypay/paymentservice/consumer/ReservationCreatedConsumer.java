package org.bookmypay.paymentservice.consumer;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.bookmypay.commonevents.events.ReservationCreatedEvent;
import org.bookmypay.paymentservice.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReservationCreatedConsumer {

    private final PaymentService paymentService;

//    Create a Kafka consumer for the reservation-created topic,
//    and make this consumer part of the payment-group consumer group.
    @KafkaListener(
            topics = "reservation-created",
            groupId = "payment-group"
    )
    public void consume(
            ReservationCreatedEvent event
    ) {

        paymentService.processPayment(event);

//        log.info(
//                "Reservation Received : {}",
//                event
//        );

    }

}