package org.example.formationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "org.example.formationservice.client")
public class FormationserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(FormationserviceApplication.class, args);
    }
}