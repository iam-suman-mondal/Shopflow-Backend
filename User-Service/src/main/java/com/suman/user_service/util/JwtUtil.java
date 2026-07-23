package com.suman.user_service.util;


import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.suman.user_service.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	
	private static String secret = "2aa8e8d71860a67967a15a52f6285739be20492dcc6353010e948181ddf51375";
	private static long expTime = 86400000; // 24 hours
	private static SecretKey key; //represent symmetric key - same key will be used in signing the token as well as verification
	
	@PostConstruct
	public void myInit() {
		key=Keys.hmacShaKeyFor(secret.getBytes());
	}
	//generate token
	public static String generateJWT(User user)
	{
		Date now=new Date();
		Date expDate=new Date(now.getTime()+expTime); 
		
		return Jwts.builder() //creates JWT builder 
				.subject(user.getEmail()) //adding subject
				.issuedAt(now) //adding iat
				.expiration(expDate) //adidng exp
				//add custom claims
				.claims			
				(Map.of("user_id", user.getId(),
						"user_role",user.getRole()))
				.signWith(key)
				.compact();
				
	}
	
}
