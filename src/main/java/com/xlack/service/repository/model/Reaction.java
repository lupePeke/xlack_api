package com.xlack.service.repository.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Reaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String messageId;
    private String userId;
    private String type;

    public Reaction(String messageId, String userId, String type) {
        this.messageId = messageId;
        this.userId = userId;
        this.type = type;
    }
}
