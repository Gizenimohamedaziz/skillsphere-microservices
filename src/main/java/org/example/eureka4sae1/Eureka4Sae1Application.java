package org.example.eureka4sae1;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import com.netflix.discovery.EurekaNamespace;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@EnableEurekaServer
@SpringBootApplication
public class Eureka4Sae1Application {

    public static void main(String[] args) {
        SpringApplication.run(Eureka4Sae1Application.class, args);
    }

}
