package com.placementportal.dto.auth;

import com.placementportal.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @NotBlank String password,
        @NotNull Role role,
        String enrollmentNo,
        String branch,
        Double cgpa,
        Integer backlogs,
        String companyName,
        String website
) {}
