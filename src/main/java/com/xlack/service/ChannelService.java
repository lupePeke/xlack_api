package com.xlack.service;

import java.util.List;

import com.xlack.service.dto.ChannelDTO;
import com.xlack.service.dto.UserDTO;

/**
 * Service interface for channel and user management operations.
 *
 * This service provides access to channel listings and user directories,
 * returning DTOs to avoid exposing internal entities.
 */
public interface ChannelService {

    /**
     * Retrieves all available channels.
     *
     * @return list of all channels as DTOs
     */
    List<ChannelDTO> getChannels();

    /**
     * Retrieves all registered users.
     *
     * @return list of all users as DTOs
     */
    List<UserDTO> getUsers();
}
