package com.placementportal.dto.student;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public record StudentUpdateRequest(
        @NotBlank String fullName,
        String phone,
        String address,
        String collegeName,
        String graduationYear,
        @DecimalMin(value = "0.0", inclusive = true) BigDecimal cgpa,
        Integer backlogs,
        String branch,
        List<String> achievements,
        Set<String> skills
) {}
