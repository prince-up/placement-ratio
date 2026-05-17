package com.placementportal.dto.job;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record JobRequest(
        @NotBlank String title,
        @NotBlank String role,
        String description,
        @NotNull BigDecimal packageLpa,
        String location,
        String jobType,
        String branchCriteria,
        Double minCgpa,
        Integer maxBacklogs,
        @NotNull LocalDate applicationDeadline,
        String oaLink,
        Set<String> requiredSkills
) {}
