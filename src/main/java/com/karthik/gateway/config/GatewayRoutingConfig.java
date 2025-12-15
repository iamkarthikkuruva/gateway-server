package com.karthik.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutingConfig {

    @Bean
    public RouteLocator configureRoutesData(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("CompanyServiceId", r -> r
                        .path("/company/**")
                        .uri("lb://COMPANY-SERVICE"))
                .route("CustomerServiceId", r -> r
                        .path("/customer/**")
                        .uri("lb://CUSTOMER-SERVICE"))
                .route("StockServiceId", r -> r
                        .path("/stock/**")
                        .uri("lb://STOCK-SERVICE"))
                .build();
    }
}
