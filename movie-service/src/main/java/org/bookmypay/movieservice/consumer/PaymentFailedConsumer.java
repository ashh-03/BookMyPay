package org.bookmypay.movieservice.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bookmypay.commonevents.event.PaymentFailedEvent;
import org.bookmypay.movieservice.service.ReservationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentFailedConsumer {

    private final ReservationService reservationService;


    @KafkaListener(
            topics = "payment-failed",
            groupId = "movie-group"
    )
    public void consume(
            PaymentFailedEvent event
    ) {

        log.info(
                "Payment failed for reservation {}",
                event.getReservationId()
        );


        reservationService.cancelReservation(
                event.getReservationId()
        );

    }
}