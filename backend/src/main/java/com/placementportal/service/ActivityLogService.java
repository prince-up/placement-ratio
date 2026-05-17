package com.placementportal.service;

import com.placementportal.entity.ActivityLog;
import com.placementportal.repository.ActivityLogRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public void record(String actorEmail, String actionType, String description) {
        activityLogRepository.save(ActivityLog.builder()
                .actorEmail(actorEmail)
                .actionType(actionType)
                .description(description)
                .createdAt(LocalDateTime.now())
                .build());
    }
}
