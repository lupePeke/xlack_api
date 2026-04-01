package com.xlack.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.xlack.service.ChannelService;
import com.xlack.service.MapperService;
import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.UserDTO;
import com.xlack.service.repository.ChannelRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Channel;
import com.xlack.service.repository.model.User;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Service
public class ChannelServiceImpl implements ChannelService {

    private final ChannelRepository channelRepository;
    private final UserRepository userRepository;
    private final MapperService mapperService;

    @Override
    public List<ChannelDTO> getChannels(){
        log.info("get channels ... ");
        List<Channel> channels = channelRepository.findAll();
        return channels.stream().map(mapperService::mapToChannelDTO).collect(Collectors.toList());
    }

    @Override
    public List<UserDTO> getUsers(){
        log.info("getUsers: fetching all users");
        List<User> users = userRepository.findAll();
        return users.stream().map(mapperService::mapToUserDTO).collect(Collectors.toList());
    }
}
