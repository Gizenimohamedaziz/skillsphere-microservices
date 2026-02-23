package org.example.apigateaway4sae1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@EnableDiscoveryClient
@SpringBootApplication
public class ApiGateaway4Sae1Application {

    public static void main(String[] args) {
        SpringApplication.run(ApiGateaway4Sae1Application.class, args);
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("Blog", r -> r.path("/articles/**")
                        .uri("lb://blog-service"))
                .build();
    }

}
