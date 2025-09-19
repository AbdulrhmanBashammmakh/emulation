package com.ab.emulation.datagen.dto;


import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    public OrderDto() {
    }

    public OrderDto(Long id, String orderNumber, LocalDateTime orderDate, String status, Double totalAmount, Long userId, List<OrderItemDto> orderItems) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.status = status;
        this.totalAmount = totalAmount;
        this.userId = userId;
        this.orderItems = orderItems;
    }

    private Long id;
    private String orderNumber;
    private LocalDateTime orderDate;
    private String status;
    private Double totalAmount;
    private Long userId;
    private List<OrderItemDto> orderItems;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderDto orderDto = (OrderDto) o;
        if (id != null ? !id.equals(orderDto.id) : orderDto.id != null) return false;
        if (orderNumber != null ? !orderNumber.equals(orderDto.orderNumber) : orderDto.orderNumber != null) return false;
        if (orderDate != null ? !orderDate.equals(orderDto.orderDate) : orderDto.orderDate != null) return false;
        if (status != null ? !status.equals(orderDto.status) : orderDto.status != null) return false;
        if (totalAmount != null ? !totalAmount.equals(orderDto.totalAmount) : orderDto.totalAmount != null) return false;
        if (userId != null ? !userId.equals(orderDto.userId) : orderDto.userId != null) return false;
        return orderItems != null ? orderItems.equals(orderDto.orderItems) : orderDto.orderItems == null;
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (orderNumber != null ? orderNumber.hashCode() : 0);
        result = 31 * result + (orderDate != null ? orderDate.hashCode() : 0);
        result = 31 * result + (status != null ? status.hashCode() : 0);
        result = 31 * result + (totalAmount != null ? totalAmount.hashCode() : 0);
        result = 31 * result + (userId != null ? userId.hashCode() : 0);
        result = 31 * result + (orderItems != null ? orderItems.hashCode() : 0);
        return result;
    }
}