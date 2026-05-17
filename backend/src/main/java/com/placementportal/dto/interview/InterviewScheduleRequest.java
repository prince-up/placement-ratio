package com.placementportal.dto.interview;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record InterviewScheduleRequest(
        @NotNull Long applicationId,
        @NotNull LocalDateTime scheduledAt,
        String meetingLink,
        String interviewerName,
        String roundName
) {}
