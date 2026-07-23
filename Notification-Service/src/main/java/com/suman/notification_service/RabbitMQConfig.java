package com.suman.notification_service;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    
    // Automatically provisions the queue, exchange, and binding on startup
    @Bean
    public Queue queue() {
        return new Queue("notificationQueue", false);
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange("notificationExchange");
    }

    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("notification.routing.key");
    }
}