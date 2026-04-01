package com.xlack.controller;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xlack.service.ReactionService;
import com.xlack.service.DirectMessageService;
import com.xlack.service.ChannelMessageService;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.dto.SendMessageRequestDTO;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@AllArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final ChannelMessageService channelMessageService;
    private final DirectMessageService directMessageService;
    private final ReactionService reactionUseCaseService;

    @PostMapping("/channel")
    public MessageDTO sendMessage(@RequestBody SendMessageRequestDTO request) {
       return channelMessageService.sendMessage(
                request.getContent(),
                request.getSenderId(),
                request.getChannelId(),
                request.getParentId()
        );
    }

    @PostMapping("/direct")
    public MessageDTO send(@RequestBody Map<String, String> body) {
        return directMessageService.sendDirectMessage(
                Long.valueOf(body.get("senderId")),
                body.get("receiverId"),
                body.get("content")
        );
    }

    @PostMapping("/reactions")
    public void react(@RequestBody Map<String, String> body) {
        reactionUseCaseService.addReaction(
            body.get("messageId"),
            body.get("userId"),
            body.get("type")
        );
    }
    
}
