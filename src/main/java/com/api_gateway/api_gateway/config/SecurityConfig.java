package com.api_gateway.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchange -> exchange

                        // 🔓 PUBLIC ENDPOINTS
                        .pathMatchers(
                                "/auth/login",
                                "/auth/public-key"
                        ).permitAll()

                        // 🔒 EVERYTHING ELSE
                        .anyExchange().authenticated()
                );

        return http.build();
    }
}
