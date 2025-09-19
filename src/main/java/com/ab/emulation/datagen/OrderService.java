package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.OrderDto;
import com.ab.emulation.datagen.dto.OrderItemDto;
import com.ab.emulation.model.Order;
import com.ab.emulation.model.OrderItem;
import com.ab.emulation.model.User;
import com.ab.emulation.model.Product;
import com.ab.emulation.repository.OrderRepository;
import com.ab.emulation.repository.OrderItemRepository;
import com.ab.emulation.repository.UserRepository;
import com.ab.emulation.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    private final Random random = new Random();
    
    // Sample data for generating realistic orders
    private final String[] statuses = {"Pending", "Processing", "Shipped", "Delivered", "Cancelled"};
    
    public OrderDto generateRandomOrder() {
        Order order = new Order();
        
        // Generate order number
        order.setOrderNumber("ORD" + String.format("%08d", random.nextInt(100000000)));
        
        // Set order date (within last 30 days)
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime orderDate = now.minusDays(random.nextInt(30));
        order.setOrderDate(orderDate);
        
        // Set status
        order.setStatus(statuses[random.nextInt(statuses.length)]);
        
        // Associate with random user if available
        List<User> users = userRepository.findAll();
        if (!users.isEmpty()) {
            User randomUser = users.get(random.nextInt(users.size()));
            order.setUser(randomUser);
        }
        
        // Save order first to get ID
        Order savedOrder = orderRepository.save(order);
        
        // Generate random order items
        List<Product> products = productRepository.findAll();
        if (!products.isEmpty()) {
            int itemCount = 1 + random.nextInt(5); // 1 to 5 items per order
            double totalAmount = 0.0;
            
            for (int i = 0; i < itemCount; i++) {
                OrderItem orderItem = new OrderItem();
                Product randomProduct = products.get(random.nextInt(products.size()));
                
                orderItem.setOrder(savedOrder);
                orderItem.setProduct(randomProduct);
                int quantity = 1 + random.nextInt(10); // 1 to 10 quantity
                orderItem.setQuantity(quantity);
                
                double unitPrice = randomProduct.getPrice() != null ? 
                    randomProduct.getPrice() : 10.0 + (random.nextDouble() * 90.0);
                orderItem.setUnitPrice(unitPrice);
                
                orderItemRepository.save(orderItem);
                
                totalAmount += quantity * unitPrice;
            }
            
            // Update total amount
            savedOrder.setTotalAmount(totalAmount);
            orderRepository.save(savedOrder);
        }
        
        // Convert to DTO
        return convertToDto(savedOrder);
    }
    
    public List<OrderDto> generateRandomOrders(int count) {
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }
        
        List<OrderDto> orders = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            orders.add(generateRandomOrder());
        }
        return orders;
    }
    
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(this::convertToDto).toList();
    }
    
    public OrderDto getOrderById(Long id) {
        Optional<Order> order = orderRepository.findById(id);
        return order.map(this::convertToDto).orElse(null);
    }
    
    public List<OrderDto> getOrdersByStatus(String status) {
        List<Order> orders = orderRepository.findByStatus(status);
        return orders.stream().map(this::convertToDto).toList();
    }
    
    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
        }
        
        return dto;
    }
}