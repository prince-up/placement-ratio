package com.placementportal.dto.interview;

import com.placementportal.entity.Interview;
import java.time.LocalDateTime;

public record InterviewResponse(
        Long id,
        Long applicationId,
        LocalDateTime scheduledAt,
        String meetingLink,
        String interviewerName,
        String roundName,
        Interview.Status status,
        Interview.ApprovalStatus approvalStatus,
        String feedback
) {}
