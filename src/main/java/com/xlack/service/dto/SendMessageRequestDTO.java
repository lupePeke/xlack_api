package com.xlack.service.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class SendMessageRequestDTO {
    private String content;
    private Long senderId;
    private String channelId;
    private String parentId;
}
