package org.bookmypay.movieservice.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bookmypay.commonevents.events.PaymentCompletedEvent;
import org.bookmypay.movieservice.service.ReservationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentCompletedConsumer {

    private final ReservationService reservationService;


    @KafkaListener(
            topics = "payment-success",
            groupId = "movie-group"
    )
    public void consume(
            PaymentCompletedEvent event
    ) {

        log.info(
                "Payment successful for reservation {}",
                event.getReservationId()
        );


        reservationService.confirmReservation(
                event.getReservationId()
        );

    }

}