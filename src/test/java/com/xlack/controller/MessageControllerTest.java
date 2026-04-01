package com.xlack.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xlack.service.ChannelMessageService;
import com.xlack.service.DirectMessageService;
import com.xlack.service.ReactionService;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.dto.SendMessageRequestDTO;

@ExtendWith(MockitoExtension.class)
class MessageControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Mock
    private ChannelMessageService channelMessageService;

    @Mock
    private DirectMessageService directMessageService;

    @Mock
    private ReactionService reactionService;

    private MessageDTO testMessage;
    private SendMessageRequestDTO sendMessageRequest;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MessageController(
                channelMessageService, directMessageService, reactionService)).build();
        
        objectMapper = new ObjectMapper();
        
        testMessage = new MessageDTO();
        testMessage.setId("msg-1");
        testMessage.setContent("Test message");
        testMessage.setSenderId(1L);
        testMessage.setSenderName("user1");
        testMessage.setChannelId("channel-1");

        sendMessageRequest = new SendMessageRequestDTO();
        sendMessageRequest.setContent("Test message");
        sendMessageRequest.setSenderId(1L);
        sendMessageRequest.setChannelId("channel-1");
        sendMessageRequest.setParentId(null);
    }

    @Test
    void sendMessage_success() throws Exception {
        when(channelMessageService.sendMessage(
                sendMessageRequest.getContent(),
                sendMessageRequest.getSenderId(),
                sendMessageRequest.getChannelId(),
                sendMessageRequest.getParentId()
        )).thenReturn(testMessage);

        mockMvc.perform(post("/api/v1/messages/channel")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sendMessageRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("msg-1"))
                .andExpect(jsonPath("$.content").value("Test message"))
                .andExpect(jsonPath("$.senderId").value(1))
                .andExpect(jsonPath("$.channelId").value("channel-1"));

        verify(channelMessageService, times(1)).sendMessage(
                sendMessageRequest.getContent(),
                sendMessageRequest.getSenderId(),
                sendMessageRequest.getChannelId(),
                sendMessageRequest.getParentId()
        );
    }

    @Test
    void sendMessage_withParentId() throws Exception {
        SendMessageRequestDTO threadedRequest = new SendMessageRequestDTO();
        threadedRequest.setContent("Reply message");
        threadedRequest.setSenderId(2L);
        threadedRequest.setChannelId("channel-1");
        threadedRequest.setParentId("msg-1");

        MessageDTO replyMessage = new MessageDTO();
        replyMessage.setId("msg-2");
        replyMessage.setContent("Reply message");
        replyMessage.setSenderId(2L);
        replyMessage.setSenderName("user2");
        replyMessage.setChannelId("channel-1");
        replyMessage.setParentId("msg-1");

        when(channelMessageService.sendMessage(
                threadedRequest.getContent(),
                threadedRequest.getSenderId(),
                threadedRequest.getChannelId(),
                threadedRequest.getParentId()
        )).thenReturn(replyMessage);

        mockMvc.perform(post("/api/v1/messages/channel")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(threadedRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.parentId").value("msg-1"));

        verify(channelMessageService, times(1)).sendMessage(
                threadedRequest.getContent(),
                threadedRequest.getSenderId(),
                threadedRequest.getChannelId(),
                threadedRequest.getParentId()
        );
    }

    @Test
    void sendMessage_emptyContent() throws Exception {
        SendMessageRequestDTO emptyRequest = new SendMessageRequestDTO();
        emptyRequest.setContent("");
        emptyRequest.setSenderId(1L);
        emptyRequest.setChannelId("channel-1");

        when(channelMessageService.sendMessage(
                emptyRequest.getContent(),
                emptyRequest.getSenderId(),
                emptyRequest.getChannelId(),
                emptyRequest.getParentId()
        )).thenReturn(testMessage);

        mockMvc.perform(post("/api/v1/messages/channel")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emptyRequest)))
                .andExpect(status().isOk());

        verify(channelMessageService, times(1)).sendMessage(
                anyString(),
                anyLong(),
                anyString(),
                nullable(String.class)
        );
    }


    @Test
    void sendDirectMessage_success() throws Exception {
        Map<String, String> request = new HashMap<>();
        request.put("senderId", "1");
        request.put("receiverId", "user-2");
        request.put("content", "Direct message");

        MessageDTO directMessage = new MessageDTO();
        directMessage.setId("dm-1");
        directMessage.setContent("Direct message");
        directMessage.setSenderId(1L);
        directMessage.setSenderName("user1");

        when(directMessageService.sendDirectMessage(1L, "user-2", "Direct message"))
                .thenReturn(directMessage);

        mockMvc.perform(post("/api/v1/messages/direct")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("dm-1"))
                .andExpect(jsonPath("$.content").value("Direct message"));

        verify(directMessageService, times(1)).sendDirectMessage(1L, "user-2", "Direct message");
    }

    @Test
    void sendDirectMessage_withVariousContent() throws Exception {
        String testContent = "Hello @user with emoji 😀";
        Map<String, String> request = new HashMap<>();
        request.put("senderId", "5");
        request.put("receiverId", "user-7");
        request.put("content", testContent);

        MessageDTO directMessage = new MessageDTO();
        directMessage.setId("dm-2");
        directMessage.setContent(testContent);
        directMessage.setSenderId(5L);
        directMessage.setSenderName("user5");

        when(directMessageService.sendDirectMessage(5L, "user-7", testContent))
                .thenReturn(directMessage);

        mockMvc.perform(post("/api/v1/messages/direct")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value(testContent));

        verify(directMessageService, times(1)).sendDirectMessage(5L, "user-7", testContent);
    }


    @Test
    void addReaction_success() throws Exception {
        Map<String, String> request = new HashMap<>();
        request.put("messageId", "msg-1");
        request.put("userId", "user-1");
        request.put("type", "thumbsUp");

        mockMvc.perform(post("/api/v1/messages/reactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(reactionService, times(1)).addReaction("msg-1", "user-1", "thumbsUp");
    }

    @Test
    void addReaction_withDifferentTypes() throws Exception {
        String[] reactionTypes = {"laugh", "love", "surprised", "sad", "angry"};

        for (String reactionType : reactionTypes) {
            Map<String, String> request = new HashMap<>();
            request.put("messageId", "msg-1");
            request.put("userId", "user-1");
            request.put("type", reactionType);

            mockMvc.perform(post("/api/v1/messages/reactions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk());

            verify(reactionService, times(1)).addReaction("msg-1", "user-1", reactionType);
        }
    }

    @Test
    void addReaction_multipleReactionsToSameMessage() throws Exception {
        Map<String, String> request1 = new HashMap<>();
        request1.put("messageId", "msg-1");
        request1.put("userId", "user-1");
        request1.put("type", "thumbsUp");

        Map<String, String> request2 = new HashMap<>();
        request2.put("messageId", "msg-1");
        request2.put("userId", "user-2");
        request2.put("type", "laugh");

        mockMvc.perform(post("/api/v1/messages/reactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/v1/messages/reactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2)))
                .andExpect(status().isOk());

        verify(reactionService, times(1)).addReaction("msg-1", "user-1", "thumbsUp");
        verify(reactionService, times(1)).addReaction("msg-1", "user-2", "laugh");
    }
}
