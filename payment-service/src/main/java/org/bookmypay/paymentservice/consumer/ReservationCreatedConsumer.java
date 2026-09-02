package org.bookmypay.paymentservice.consumer;



import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    private final ObjectMapper objectMapper;

//    Create a Kafka consumer for the reservation-created topic,
//    and make this consumer part of the payment-group consumer group.
    @KafkaListener(
            topics = "reservation-created",
            groupId = "payment-group"
    )
    public void consume(
            String payload
    ) {

        try {

            ReservationCreatedEvent event =
                    objectMapper.readValue(
                            payload,
                            ReservationCreatedEvent.class
                    );


            paymentService.processPayment(
                    event
            );


        }catch (JsonProcessingException ex) {

            log.error(
                    "Failed to deserialize reservation event",
                    ex
            );

            throw new RuntimeException(
                    "Invalid reservation event",
                    ex
            );
        }

//        log.info(
//                "Reservation Received : {}",
//                event
//        );

    }

}