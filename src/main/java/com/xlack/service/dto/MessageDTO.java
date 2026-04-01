package com.xlack.service.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MessageDTO {
    private String id;
    private String content;
    private Long senderId;
    private String senderName;
    private String channelId;
    private LocalDateTime createdAt;
    private String parentId; // Just the ID, not the full object
}