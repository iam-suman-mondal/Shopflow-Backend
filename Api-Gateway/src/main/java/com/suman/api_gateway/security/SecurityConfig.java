package com.suman.api_gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;

import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;

import org.springframework.security.web.server.SecurityWebFilterChain;

import org.springframework.security.web.server.authentication.AuthenticationWebFilter;
import org.springframework.security.web.server.authentication.HttpStatusServerEntryPoint;
import org.springframework.security.web.server.authentication.ServerAuthenticationEntryPointFailureHandler;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final JwtAuthenticationManager authenticationManager;
    private final JwtServerAuthenticationConverter authenticationConverter;

    public SecurityConfig(
            JwtAuthenticationManager authenticationManager,
            JwtServerAuthenticationConverter authenticationConverter) {

        this.authenticationManager = authenticationManager;
        this.authenticationConverter = authenticationConverter;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(
            ServerHttpSecurity http) {

        AuthenticationWebFilter jwtFilter =
                new AuthenticationWebFilter(authenticationManager);

        jwtFilter.setServerAuthenticationConverter(
                authenticationConverter
        );

        // IMPORTANT:
        // Invalid JWT -> immediately return 401
        jwtFilter.setAuthenticationFailureHandler(
                new ServerAuthenticationEntryPointFailureHandler(
                        new HttpStatusServerEntryPoint(
                                HttpStatus.UNAUTHORIZED
                        )
                )
        );

        return http
        		.cors(cors -> {})
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .formLogin(
                        ServerHttpSecurity.FormLoginSpec::disable
                )

                .httpBasic(
                        ServerHttpSecurity.HttpBasicSpec::disable
                )

                .authorizeExchange(exchange -> exchange

                		 // Preflight request allow
                        .pathMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        
                        .pathMatchers(
                                "/api/auth/login",
                                "/api/auth/signup"
                        )
                        .permitAll()

                        .pathMatchers("/api/orders/**")
                        .hasRole("USER")

                        .pathMatchers("/api/inventory/**")
                        .hasRole("ADMIN")

                        .anyExchange()
                        .authenticated()
                )

                .addFilterAt(
                        jwtFilter,
                        SecurityWebFiltersOrder.AUTHENTICATION
                )

                .build();
    }
}