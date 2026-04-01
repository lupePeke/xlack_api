package com.xlack.service.impl;

import org.springframework.stereotype.Service;

import com.xlack.publisher.MessagePublisher;
import com.xlack.service.DirectMessageService;
import com.xlack.service.MapperService;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.exception.ResourceNotFoundException;
import com.xlack.service.repository.MessageRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Message;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Service
public class DirectMessageServiceImpl implements DirectMessageService {

    private final MessageRepository repository;
    private final MessagePublisher publisher;
    private final UserRepository userRepository;
    private final MapperService mapperService;

    @Override
    public MessageDTO sendDirectMessage(Long senderId, String receiverId, String content) {

        log.info("sendDirectMessage: sender={} receiver={} content={}", senderId, receiverId, content);

        userRepository.findById(senderId)
            .orElseThrow(() -> new ResourceNotFoundException("Sender not found: " + senderId));

        userRepository.findByUsername(receiverId)
            .orElseThrow(() -> new ResourceNotFoundException("Receiver not found: " + receiverId));

        String channelId = buildDirectChannelId(String.valueOf(senderId), receiverId);
        Message message = new Message(content, senderId, channelId);
        repository.save(message);
        publisher.publishToChannel(message);
        return mapperService.mapToMessageDTO(message);
    }

    private String buildDirectChannelId(String u1, String u2) {
        return u1.compareTo(u2) < 0 ? u1 + "_" + u2 : u2 + "_" + u1;
    }
}
