package com.suman.api_gateway.filter;

import com.suman.api_gateway.security.AuthenticatedUser;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;

import org.springframework.core.Ordered;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Component;

import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class UserHeaderFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        return exchange.getPrincipal()
                .cast(Authentication.class)

                .map(Authentication::getPrincipal)

                .filter(AuthenticatedUser.class::isInstance)

                .cast(AuthenticatedUser.class)

                .map(user -> {

                    return exchange.mutate()
                            .request(request -> request.headers(headers -> {

                                // Never trust identity headers from client
                                headers.remove("X-User-Id");
                                headers.remove("X-User-Email");

                                // Add trusted authenticated user info
                                headers.set(
                                        "X-User-Id",
                                        user.userId()
                                );

                                headers.set(
                                        "X-User-Email",
                                        user.email()
                                );
                            }))
                            .build();
                })

                // If no authenticated user, use original exchange
                .defaultIfEmpty(exchange)

                // Forward EXACTLY ONCE
                .flatMap(chain::filter);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}