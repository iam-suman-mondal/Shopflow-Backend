package com.suman.inventory_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
	
	@GetMapping("/{productId}")
    public boolean isInStock(@PathVariable String productId) {
        // Mock logic: fail on purpose for product "999" to test the circuit breaker
        if ("999".equals(productId)) {
            throw new RuntimeException("Simulated database timeout!");
        }
        return true; 
    }

}
