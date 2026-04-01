package com.xlack.service.repository.model;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Channel {

    @Id
    private String channelId;
    private String name;
}
