package com.suman.user_service.dto;

import com.suman.user_service.entity.Role;

public record LoginResponseDto(Long userId, String name, String email, Role role, String token) {

}
