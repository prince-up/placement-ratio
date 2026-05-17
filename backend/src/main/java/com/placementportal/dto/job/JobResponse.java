package com.placementportal.dto.job;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record JobResponse(
        Long id,
        Long companyId,
        String companyName,
        String title,
        String role,
        String description,
        BigDecimal packageLpa,
        String location,
        String jobType,
        String branchCriteria,
        Double minCgpa,
        Integer maxBacklogs,
        LocalDate applicationDeadline,
        String oaLink,
        Set<String> requiredSkills,
        boolean active
) {}
