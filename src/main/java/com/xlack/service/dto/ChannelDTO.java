package com.xlack.service.dto;

import lombok.Data;

/**
 * Data Transfer Object for Channel information.
 *
 * Used to expose channel data in API responses without
 * revealing internal entity details.
 */
@Data
public class ChannelDTO {
    /** Unique identifier for the channel */
    private String channelId;
    /** Display name of the channel */
    private String name;
}