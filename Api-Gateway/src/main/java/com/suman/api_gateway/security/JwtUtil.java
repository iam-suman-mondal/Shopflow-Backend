package com.suman.api_gateway.security;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	
	private static String secret = "2aa8e8d71860a67967a15a52f6285739be20492dcc6353010e948181ddf51375";
	private static SecretKey key; //represent symmetric key - same key will be used in signing the token as well as verification
	
	@PostConstruct
	public void myInit() {
		key=Keys.hmacShaKeyFor(secret.getBytes());
	}

	public Claims verifyJwtAndExtractClaims(String jwt) {
		return Jwts.parser() //creates a builder to parse JWT
				.verifyWith(key) //verifying signature
				.build() //builds JWT parser 
				.parseSignedClaims(jwt) //in case of invalid JWT - throws exception
				.getPayload();//extracting the claims
	}
	
}
