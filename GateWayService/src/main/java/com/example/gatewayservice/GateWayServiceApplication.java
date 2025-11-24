package com.example.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class GateWayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GateWayServiceApplication.class, args);
    }

    /*@Bean
    RouteLocator routeLocator(RouteLocatorBuilder builder)
    {
        return builder
                .routes()
                .route(r-> r.path("/v1/enseignants/**").uri("http://localhost:8081"))
                .route(r-> r.path("/v1/chercheurs/**").uri("http://localhost:8082"))
                .route(r-> r.path("/v1/projets/").filters(f-> f.addRequestParameter("a", "5")).uri("http://localhost:8083"))
                .build();
    }*/

    @Bean
    DiscoveryClientRouteDefinitionLocator routeLoc(ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp){
        return  new DiscoveryClientRouteDefinitionLocator(rdc,dlp);
    }

}
