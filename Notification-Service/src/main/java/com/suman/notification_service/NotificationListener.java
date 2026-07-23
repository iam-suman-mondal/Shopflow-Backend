package com.suman.notification_service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final JavaMailSender mailSender;

    // Constructor injection for JavaMailSender
    public NotificationListener(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @RabbitListener(queues = "notificationQueue")
    public void handleNotification(String message) {
        System.out.println(">>>>>>>>>> Received event from RabbitMQ: " + message);

        try {
            SimpleMailMessage email = new SimpleMailMessage();
            email.setFrom("testserverxm01@gmail.com");
            email.setTo("sumanmondalgaming@gmail.com");
            email.setSubject("New Order Confirmation");
            email.setText(message);

            mailSender.send(email);
            System.out.println("|||||||||||| Email sent successfully!");
            
        } catch (Exception e) {
            System.err.println(" XXXXXXXXXXX Failed to send email: " + e.getMessage());
        }
    }
}