package org.bookmypay.paymentservice.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bookmypay.commonevents.events.PaymentRefundRequiredEvent;
import org.bookmypay.paymentservice.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentRefundConsumer {

    private final PaymentService paymentService;


    @KafkaListener(
            topics = "payment-refund-required",
            groupId = "refund-group"
    )
    public void consume(
            PaymentRefundRequiredEvent event
    ) {

        paymentService.refund(
                event
        );

    }
}