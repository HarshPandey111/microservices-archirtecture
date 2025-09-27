package com.example.notification_server;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationListener {

    @RabbitListener(queues = "user.registration.queue")
    public void handleUserRegistration(String message) {
        System.out.println("==============================================");
        System.out.println("Received Message: " + message);
        System.out.println("Now sending a welcome email...");
        System.out.println("==============================================");
    }
}
