package com.suman.api_gateway.security;

import io.jsonwebtoken.Claims;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class JwtAuthenticationManager
        implements ReactiveAuthenticationManager {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationManager(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Authentication> authenticate(
            Authentication authentication) {

        String token =
                authentication.getCredentials().toString();

        return Mono.fromCallable(() -> {

            // Throws JwtException if:
            // - signature invalid
            // - token expired
            // - malformed token
            Claims claims =
                    jwtUtil.verifyJwtAndExtractClaims(token);

            Number userIdClaim =
                    claims.get("user_id", Number.class);

            if (userIdClaim == null) {
                throw new BadCredentialsException(
                        "JWT does not contain user_id"
                );
            }

            String userId =
                    userIdClaim.toString();

            String email =
                    claims.getSubject();

            String role =
                    claims.get(
                            "user_role",
                            String.class
                    );

            if (email == null || role == null) {
                throw new BadCredentialsException(
                        "Required JWT claims are missing"
                );
            }

            AuthenticatedUser user =
                    new AuthenticatedUser(
                            userId,
                            email
                    );

            return (Authentication)
                    new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            List.of(
                                    new SimpleGrantedAuthority(
                                            role
                                    )
                            )
                    );
        })

        .onErrorMap(
                io.jsonwebtoken.JwtException.class,
                e -> new BadCredentialsException(
                        "Invalid or expired JWT Token",
                        e
                )
        );
    }
}