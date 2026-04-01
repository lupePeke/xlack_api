package com.xlack.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.xlack.service.ChannelService;
import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.UserDTO;


@ExtendWith(MockitoExtension.class)
class ManageControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ChannelService channelService;

    private ChannelDTO testChannel1;
    private ChannelDTO testChannel2;
    private UserDTO testUser1;
    private UserDTO testUser2;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new ManageController(channelService)).build();
        
        testChannel1 = new ChannelDTO();
        testChannel1.setChannelId("1");
        testChannel1.setName("general");

        testChannel2 = new ChannelDTO();
        testChannel2.setChannelId("2");
        testChannel2.setName("random");

        testUser1 = new UserDTO();
        testUser1.setId(1L);
        testUser1.setUsername("user1");

        testUser2 = new UserDTO();
        testUser2.setId(2L);
        testUser2.setUsername("user2");
    }

    @Test
    void getChannels_success() throws Exception {
        List<ChannelDTO> channels = Arrays.asList(testChannel1, testChannel2);
        when(channelService.getChannels()).thenReturn(channels);

        mockMvc.perform(get("/manage/channels")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].channelId").value("1"))
                .andExpect(jsonPath("$[0].name").value("general"))
                .andExpect(jsonPath("$[1].channelId").value("2"))
                .andExpect(jsonPath("$[1].name").value("random"));

        verify(channelService, times(1)).getChannels();
    }

    @Test
    void getChannels_empty() throws Exception {
        when(channelService.getChannels()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/manage/channels")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(channelService, times(1)).getChannels();
    }

    @Test
    void getChannels_singleChannel() throws Exception {
        List<ChannelDTO> channels = Arrays.asList(testChannel1);
        when(channelService.getChannels()).thenReturn(channels);

        mockMvc.perform(get("/manage/channels")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].channelId").value("1"))
                .andExpect(jsonPath("$[0].name").value("general"));

        verify(channelService, times(1)).getChannels();
    }


    @Test
    void getUsers_success() throws Exception {
        List<UserDTO> users = Arrays.asList(testUser1, testUser2);
        when(channelService.getUsers()).thenReturn(users);

        mockMvc.perform(get("/manage/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("user1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].username").value("user2"));

        verify(channelService, times(1)).getUsers();
    }

    @Test
    void getUsers_empty() throws Exception {
        when(channelService.getUsers()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/manage/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(channelService, times(1)).getUsers();
    }

    @Test
    void getUsers_singleUser() throws Exception {
        List<UserDTO> users = Arrays.asList(testUser1);
        when(channelService.getUsers()).thenReturn(users);

        mockMvc.perform(get("/manage/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("user1"));

        verify(channelService, times(1)).getUsers();
    }

    @Test
    void getUsers_multipleUsers() throws Exception {
        UserDTO user3 = new UserDTO();
        user3.setId(3L);
        user3.setUsername("user3");

        List<UserDTO> users = Arrays.asList(testUser1, testUser2, user3);
        when(channelService.getUsers()).thenReturn(users);

        mockMvc.perform(get("/manage/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[2].id").value(3))
                .andExpect(jsonPath("$[2].username").value("user3"));

        verify(channelService, times(1)).getUsers();
    }
}