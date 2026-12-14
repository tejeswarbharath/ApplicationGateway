package com.practical.retailapplicationgateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class GatewaySecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(
            ServerHttpSecurity http) {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeExchange(exchanges -> exchanges

                        // Product catalog read API
                        .pathMatchers(
                                HttpMethod.GET,
                                "/api/products/**"
                        ).permitAll()

                        // Existing permitted routes
                        .pathMatchers(
                                "/api/orders/**",
                                "/api/inventory/**",
                                "/api/customer/**",
                                "/api/payment/**"
                        ).permitAll()

                        // Everything else requires authentication
                        .anyExchange().authenticated()
                );

        return http.build();
    }
}