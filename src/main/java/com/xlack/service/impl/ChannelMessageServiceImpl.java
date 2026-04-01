package com.xlack.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xlack.publisher.MessagePublisher;
import com.xlack.service.UserMentionService;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.ChannelMessageService;
import com.xlack.service.MapperService;
import com.xlack.service.exception.ResourceNotFoundException;
import com.xlack.service.exception.UserNotInChannelException;
import com.xlack.service.repository.ChannelMemberRepository;
import com.xlack.service.repository.MessageRepository;
import com.xlack.service.repository.NotificationRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Message;
import com.xlack.service.repository.model.Notification;
import com.xlack.service.repository.model.User;
import com.xlack.service.util.NotificationPublisher;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Service
public class ChannelMessageServiceImpl implements ChannelMessageService {

    private final MapperService mapperService;
    private final UserRepository userRepository;
    private final MessagePublisher messagePublisher;
    private final MessageRepository messageRepository;
    private final UserMentionService mentionService;
    private final NotificationPublisher notificationPublisher;
    private final NotificationRepository notificationRepository;
    private final ChannelMemberRepository channelMemberRepository;
    

    @Override
    public MessageDTO sendMessage(String content, Long senderId, String channelId, String parentId) {

        log.info("sendMessage: validating user {} in channel {}", senderId, channelId);
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + senderId));

        boolean isMember = channelMemberRepository.existsByUserIdAndChannelId(senderId, channelId);
        if (!isMember) {
            throw new UserNotInChannelException("User " + senderId + " is not a member of channel " + channelId);
        }

        Message parent = null;
        if (parentId != null) {
            parent = messageRepository.findById(parentId)
                .orElseThrow(() -> new ResourceNotFoundException("Parent message not found: " + parentId));
        }

        Message message = new Message(content, senderId, sender.getUsername(), channelId, parent);
        messageRepository.save(message);
        messagePublisher.publishToChannel(message);
        
        List<String> mentions = mentionService.extractMentions(content);
        for (String username : mentions) {
            userRepository.findByUsername(username).ifPresent(user -> {
                Notification notification = new Notification(
                    user.getUsername(),
                    content
                );
                notificationRepository.save(notification);        
                notificationPublisher.notifyUser(user.getId(), notification);
            });
        }
        return mapperService.mapToMessageDTO(message);
    }
}
