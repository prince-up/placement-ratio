package com.placementportal.dto.interview;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record InterviewScheduleByRegistrationRequest(
        @NotBlank String enrollmentNo,
        @NotNull Long jobId,
        @NotNull LocalDateTime scheduledAt,
        String meetingLink,
        String interviewerName,
        String roundName
) {}
