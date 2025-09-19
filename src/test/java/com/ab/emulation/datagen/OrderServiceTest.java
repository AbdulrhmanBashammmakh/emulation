package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.OrderDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class OrderServiceTest {
    
    @Autowired
    private OrderService orderService;
    
    @Test
    void generateRandomOrder() {
        OrderDto order = orderService.generateRandomOrder();
        
        assertNotNull(order);
        assertNotNull(order.getOrderNumber());
        assertNotNull(order.getOrderDate());
        assertNotNull(order.getStatus());
    }
}