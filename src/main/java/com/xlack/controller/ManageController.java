package com.xlack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xlack.service.ChannelService;
import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.UserDTO;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/manage")
public class ManageController {

    private final ChannelService channelService;

    @GetMapping("/channels")
    public List<ChannelDTO> getChannels(){
        return channelService.getChannels();
    }

    @GetMapping("/users")
    public List<UserDTO> getUsers(){
        return channelService.getUsers();
    }
}
