package com.xlack.service;

import org.springframework.stereotype.Service;

import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.dto.NotificationDTO;
import com.xlack.service.dto.UserDTO;
import com.xlack.service.repository.model.Channel;
import com.xlack.service.repository.model.Message;
import com.xlack.service.repository.model.Notification;
import com.xlack.service.repository.model.User;


@Service
public class MapperService {

    /**
     * Maps a Channel entity to ChannelDTO.
     *
     * @param channel the Channel entity
     * @return the corresponding ChannelDTO
     */
    public ChannelDTO mapToChannelDTO(Channel channel) {
        ChannelDTO dto = new ChannelDTO();
        dto.setChannelId(channel.getChannelId());
        dto.setName(channel.getName());
        return dto;
    }

    /**
     * Maps a User entity to UserDTO.
     *
     * @param user the User entity
     * @return the corresponding UserDTO
     */
    public UserDTO mapToUserDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        return dto;
    }

    /**
     * Maps a Message entity to MessageDTO.
     *
     * @param message the Message entity
     * @return the corresponding MessageDTO
     */
    public MessageDTO mapToMessageDTO(Message message) {
        MessageDTO dto = new MessageDTO();
        dto.setId(message.getId());
        dto.setContent(message.getContent());
        dto.setSenderId(message.getSenderId());
        dto.setSenderName(message.getSenderName());
        dto.setChannelId(message.getChannelId());
        dto.setCreatedAt(message.getCreatedAt());
        dto.setParentId(message.getParentMessage() != null ? message.getParentMessage().getId() : null);
        return dto;
    }

    /**
     * Maps a Notification entity to NotificationDTO.
     *
     * @param notification the Notification entity
     * @return the corresponding NotificationDTO
     */
    public NotificationDTO mapToNotificationDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        dto.setUserId(notification.getUserId());
        dto.setMessage(notification.getMessage());
        dto.setRead(notification.isReadIn());
        dto.setCreatedAt(notification.getCreatedAt());
        return dto;
    }
}