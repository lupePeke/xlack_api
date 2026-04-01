package com.xlack.service.util;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Component
public class NotificationPublisher {
    
    private final SimpMessagingTemplate template;

    public void notifyUser(Long userId, Object payload) {
        template.convertAndSend("/topic/notifications/" + userId, payload);
        log.info("send the notification to user: {}", userId);
    }

    public void notifyReaction(String messageId, String reaction){
        template.convertAndSend("/topic/reactions" + messageId, reaction);
        log.info("send the reaction {} to messageId: {}", reaction, messageId);
    }
}
