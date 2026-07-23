package com.suman.user_service.service;

import com.suman.user_service.dto.LoginResponseDto;
import com.suman.user_service.entity.User;

public interface UserService {

	LoginResponseDto signin(String email, String password);
	
	User signup(User newUser);
	
}
