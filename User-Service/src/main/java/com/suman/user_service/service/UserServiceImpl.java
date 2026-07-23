package com.suman.user_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.suman.user_service.dto.LoginResponseDto;
import com.suman.user_service.entity.User;
import com.suman.user_service.repository.UserRepository;
import com.suman.user_service.util.JwtUtil;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	// sign in
	@Override
	public LoginResponseDto signin(String email, String password) {
		User user = userRepository.findByEmailAndPasswordAndIsActiveTrue(email, password)
				.orElseThrow(() -> new RuntimeException());
		String token = JwtUtil.generateJWT(user);
		return new LoginResponseDto(user.getId(), user.getName(), user.getEmail(), user.getRole(), token);
		
	}

	// Sign up
	@Transactional(readOnly = false)
	@Override
	public User signup(User newUser) {
		if (userRepository.existsByEmail(newUser.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        return userRepository.save(newUser);
	}

}
