package com.placementportal.dto.auth;

import com.placementportal.entity.Role;

public record AuthResponse(
        String token,
        String tokenType,
        Long userId,
        String fullName,
        String email,
        Role role
) {}
