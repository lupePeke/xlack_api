package com.xlack.publisher;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.xlack.service.repository.model.Message;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class MessagePublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public MessagePublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void publishToChannel(Message message) {
        String destination = "/topic/channel/" + message.getChannelId();
        log.info("publish to channel {}", destination);
        messagingTemplate.convertAndSend(destination, message);
    }
}
