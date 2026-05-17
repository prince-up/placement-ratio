package com.placementportal.service;

import com.placementportal.dto.notification.NotificationResponse;
import com.placementportal.entity.Notification;
import com.placementportal.entity.User;
import com.placementportal.repository.NotificationRepository;
import com.placementportal.repository.UserRepository;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.websocket.NotificationWebSocketService;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationWebSocketService notificationWebSocketService;

    @Transactional
    public NotificationResponse create(Long userId, String title, String message, String category) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Notification notification = Notification.builder()
                .user(user)
                .title(title)
                .message(message)
                .category(category)
                .readStatus(false)
                .createdAt(LocalDateTime.now())
                .build();
        Notification saved = notificationRepository.save(notification);
        NotificationResponse response = map(saved);
        notificationWebSocketService.broadcast(response);
        return response;
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> forUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream().map(this::map).toList();
    }

    @Transactional(readOnly = true)
    public long unreadCount(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return notificationRepository.countByUserIdAndReadStatusFalse(user.getId());
    }

    @Transactional
    public NotificationResponse markRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
        notification.setReadStatus(true);
        NotificationResponse response = map(notificationRepository.save(notification));
        notificationWebSocketService.broadcast(response);
        return response;
    }

    private NotificationResponse map(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getUser().getId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getCategory(),
                notification.isReadStatus(),
                notification.getCreatedAt());
    }
}
