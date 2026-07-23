package com.suman.order_service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final InventoryClient inventoryClient;
    private final RabbitTemplate rabbitTemplate;

    public OrderController(InventoryClient inventoryClient, RabbitTemplate rabbitTemplate) {
        this.inventoryClient = inventoryClient;
        this.rabbitTemplate = rabbitTemplate;
    }
	
    @PostMapping("/{productId}")
    @CircuitBreaker(name = "inventory", fallbackMethod = "fallbackOrder")
    public String placeOrder(@PathVariable String productId, @RequestHeader("X-User-Id") Long userId, @RequestHeader("X-User-Email") String email) {
        // 1. Synchronous call
        boolean inStock = inventoryClient.isInStock(productId);
        
        if (inStock) {
            // 2. Asynchronous call
            String message = "Order placed successfully for product: " + productId + " && userId: " + userId + " && email: " + email;
            rabbitTemplate.convertAndSend("notificationExchange", "notification.routing.key", message);
            return message;
        }
        return "Order failed: Product out of stock.";
    }

    // Fallback must have the same signature + Throwable
    public String fallbackOrder(String productId, Throwable throwable) {
        return "Fallback triggered: Inventory service is currently unavailable. Your order for " + productId + " is queued.";
    }
    
}
