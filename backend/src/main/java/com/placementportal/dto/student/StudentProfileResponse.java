package com.placementportal.dto.student;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public record StudentProfileResponse(
        Long id,
        String fullName,
        String email,
        String enrollmentNo,
        String branch,
        BigDecimal cgpa,
        Integer backlogs,
        String phone,
        String collegeName,
        String graduationYear,
        List<String> achievements,
        Set<String> skills,
        Double resumeScore,
        Integer ranking
) {}
