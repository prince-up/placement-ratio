package com.placementportal.websocket;

import com.placementportal.dto.notification.NotificationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationWebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    public void broadcast(NotificationResponse notification) {
        messagingTemplate.convertAndSend("/topic/notifications/" + notification.userId(), notification);
    }
}
