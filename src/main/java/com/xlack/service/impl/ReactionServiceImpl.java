package com.xlack.service.impl;

import org.springframework.stereotype.Service;

import com.xlack.service.ReactionService;
import com.xlack.service.repository.ReactionRepository;
import com.xlack.service.repository.model.Reaction;
import com.xlack.service.util.NotificationPublisher;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Service
public class ReactionServiceImpl implements ReactionService {

    private final ReactionRepository repository;
     private final NotificationPublisher notificationPublisher;


    @Override
    public void addReaction(String messageId, String userId, String type) {
        log.info("addReaction: messageId={} userId={} type={}", messageId, userId, type);
        boolean exists = repository.existsByMessageIdAndUserIdAndType(messageId, userId, type);
        if (!exists) {
            repository.save(new Reaction(messageId, userId, type));
            notificationPublisher.notifyReaction(messageId, type);
        }
    }
}
