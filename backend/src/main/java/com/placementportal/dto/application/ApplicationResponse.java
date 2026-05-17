package com.placementportal.dto.application;

import com.placementportal.entity.Application;
import java.time.LocalDateTime;

public record ApplicationResponse(
        Long id,
        Long studentId,
        String studentName,
        Long jobId,
        String jobTitle,
        Application.Status status,
        String remarks,
        LocalDateTime appliedAt,
        LocalDateTime updatedAt
) {}
