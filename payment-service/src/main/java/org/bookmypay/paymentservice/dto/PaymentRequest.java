package org.bookmypay.paymentservice.dto;


import lombok.Data;


@Data
public class PaymentRequest {


    private Double amount;

    private String paymentMethod;


}