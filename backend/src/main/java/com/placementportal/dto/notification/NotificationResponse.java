package com.placementportal.dto.notification;

import java.time.LocalDateTime;

public record NotificationResponse(
        Long id,
        Long userId,
        String title,
        String message,
        String category,
        boolean readStatus,
        LocalDateTime createdAt
) {}
