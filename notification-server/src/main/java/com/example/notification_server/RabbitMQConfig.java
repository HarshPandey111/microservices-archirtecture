package com.example.notification_server;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String USER_REGISTRATION_QUEUE = "user.registration.queue";

    @Bean
    public Queue userRegistrationQueue() {
        return QueueBuilder
                .durable(USER_REGISTRATION_QUEUE)
                .build();
    }
}
