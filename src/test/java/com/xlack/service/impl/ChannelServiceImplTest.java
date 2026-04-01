package com.xlack.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.UserDTO;
import com.xlack.service.repository.ChannelRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Channel;
import com.xlack.service.repository.model.User;

@ExtendWith(MockitoExtension.class)
class ChannelServiceImplTest {

    @Mock
    private ChannelRepository channelRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ChannelServiceImpl service;

    @Test
    void getChannels() {
        Channel channel1 = new Channel();
        channel1.setChannelId("1");
        channel1.setName("general");
        Channel channel2 = new Channel();
        channel2.setChannelId("2");
        channel2.setName("random");
        List<Channel> channels = Arrays.asList(channel1, channel2);
        when(channelRepository.findAll()).thenReturn(channels);

        List<ChannelDTO> result = service.getChannels();

        assertEquals(2, result.size());
        verify(channelRepository).findAll();
    }

    @Test
    void getUsers() {
        List<User> users = Arrays.asList(new User(1L, "user1"), new User(2L, "user2"));
        when(userRepository.findAll()).thenReturn(users);

        List<UserDTO> result = service.getUsers();

        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }
}