package com.xlack.service.exception;

/**
 * Exception thrown when a user attempts to perform an action
 * in a channel they are not a member of.
 *
 * This exception is mapped to HTTP 403 status in the global
 * exception handler for API responses.
 */
public class UserNotInChannelException extends RuntimeException {

    /**
     * Constructs a new UserNotInChannelException with the specified message.
     *
     * @param message the detail message
     */
    public UserNotInChannelException(String message) {
        super(message);
    }
}
