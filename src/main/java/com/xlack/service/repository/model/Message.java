package com.xlack.service.repository.model;

import java.time.LocalDateTime;
import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Data;

@Entity
@Data
public class Message {

    @Id
    private String id;

    private String content;
    private Long senderId;
    private String senderName;
    private String channelId;
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Message parentMessage;

    public Message() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
    }

    public Message(String content, Long senderId, String channelId) {
        this();
        this.content = content;
        this.senderId = senderId;
        this.channelId = channelId;
    }

    public Message(String content, Long senderId, String senderName, String channelId, Message parentMessage) {
        this(content, senderId, channelId);
        this.parentMessage = parentMessage;
        this.senderName = senderName;
    }
}
