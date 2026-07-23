package com.suman.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suman.user_service.dto.LoginRequestDto;
import com.suman.user_service.entity.User;
import com.suman.user_service.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthContoller {

	@Autowired
	private UserService userService;
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDto dto) {
		return ResponseEntity.ok(userService.signin(dto.email(), dto.password()));
	}
	
	@PostMapping("/signup")
	public ResponseEntity<?> signup(@RequestBody User user) {
		userService.signup(user);
		return ResponseEntity.status(HttpStatus.CREATED).body("Signup Successful.");
	}
	
}
