package com.suman.api_gateway.security;

public record AuthenticatedUser(
        String userId,
        String email
) {
}