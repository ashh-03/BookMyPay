package org.bookmypay.commonevents.events;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRefundRequiredEvent {

    private String paymentId;

    private String reservationId;

    private Long userId;

    private Double amount;

    private String reason;
}