package com.xlack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Xlack API.
 *
 * This Spring Boot application provides a real-time messaging platform
 * with features like channel messaging, direct messages, reactions,
 * and user mentions.
 *
 * @author Xlack Team
 * @version 1.0.0
 */
@SpringBootApplication
public class XlackApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(XlackApplication.class, args);
    }
}