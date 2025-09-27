package com.example.user_service;

import org.springframework.amqp.core.Queue; // <-- This line is corrected
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private Queue userRegistrationQueue; // Renamed for clarity

    // This will inject the property from your Git repository via the Config Server
    @Value("${message.greeting}")
    private String greetingMessage;

    // New endpoint to test the Config Server
    @GetMapping("/users/message")
    public String getMessage() {
        return greetingMessage;
    }

    @GetMapping("/users/{id}")
    @Cacheable(value = "users", key = "#id")
    public String getUserById(@PathVariable String id) {
        // Simulate a slow database call
        try {
            System.out.println("Fetching user " + id + " from database...");
            Thread.sleep(3000L);

            // Send a message to RabbitMQ
            String message = "New user created with ID: " + id;
            rabbitTemplate.convertAndSend(userRegistrationQueue.getName(), message);
            System.out.println("Sent message to RabbitMQ: " + message);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "User details for ID: " + id;
    }
}