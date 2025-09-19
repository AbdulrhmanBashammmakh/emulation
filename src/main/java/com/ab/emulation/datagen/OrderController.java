package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping("/generate")
    public OrderDto generateOrder() {
        return orderService.generateRandomOrder();
    }
    
    @PostMapping("/generate/{count}")
    public List<OrderDto> generateOrders(@PathVariable int count) {
        return orderService.generateRandomOrders(count);
    }
    
    @GetMapping
    public List<OrderDto> getAllOrders() {
        return orderService.getAllOrders();
    }
    
    @GetMapping("/{id}")
    public OrderDto getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
    
    @GetMapping("/status/{status}")
    public List<OrderDto> getOrdersByStatus(@PathVariable String status) {
        return orderService.getOrdersByStatus(status);
    }
}