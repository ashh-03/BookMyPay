package org.bookmypay.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication(

        // this even dont need because its automatically scan whole application...but still
        //----explicitly telling to scan
        scanBasePackages = {
                "org.bookmypay.userservice",
                "org.bookmypay.commonsecurity"
        }
)
public class UserServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(UserServiceApplication.class, args);
    }

}
