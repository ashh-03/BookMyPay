package org.bookmypay.paymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication(
        // this even dont need because its automatically scan whole application...but still
        //----explicitly telling to scan
        scanBasePackages = {
        "org.bookmypay.paymentservice",
        "org.bookmypay.commonsecurity",
        "org.bookmypay.commonevent"
})
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }

}
