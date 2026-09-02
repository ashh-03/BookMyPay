package org.bookmypay.movieservice.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bookmypay.commonevents.events.PaymentCompletedEvent;
import org.bookmypay.commonevents.events.PaymentRefundRequiredEvent;
import org.bookmypay.movieservice.service.ReservationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentCompletedConsumer {

    private final ReservationService reservationService;

    private final KafkaTemplate<String, PaymentRefundRequiredEvent>
            kafkaTemplate;


    @KafkaListener(
            topics = "payment-success",
            groupId = "movie-group"
    )
    public void consume(
            PaymentCompletedEvent event
    ) {

        boolean confirmed =
                reservationService.confirmReservation(
                        event.getReservationId()
                );


        if (!confirmed) {

            PaymentRefundRequiredEvent refundEvent =

                    PaymentRefundRequiredEvent.builder()

                            .paymentId(
                                    event.getPaymentId()
                            )

                            .reservationId(
                                    event.getReservationId()
                            )

                            .userId(
                                    event.getUserId()
                            )

                            .amount(
                                    event.getAmount()
                            )

                            .reason(
                                    "Reservation expired before payment confirmation"
                            )

                            .build();


            kafkaTemplate.send(
                    "payment-refund-required",
                    refundEvent
            );
        }
    }
}