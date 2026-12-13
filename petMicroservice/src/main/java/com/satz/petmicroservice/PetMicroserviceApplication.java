package com.satz.petmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication(scanBasePackages = {"com.satz.petmicroservice", "com.satz.common"})
@EntityScan(basePackages = {"com.satz.petmicroservice", "com.satz.common"})
public class PetMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PetMicroserviceApplication.class, args);
    }

}
