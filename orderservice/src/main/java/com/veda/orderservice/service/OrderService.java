package com.veda.orderservice.service;

import com.veda.orderservice.model.Order;
import com.veda.orderservice.queue.OrderQueueService;
import com.veda.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final OrderQueueService queueService;

    public OrderService(OrderRepository repository, OrderQueueService queueService) {
        this.repository = repository;
        this.queueService = queueService;
    }

    public Order createOrder(Order order) {

        // Set initial status
        order.setStatus("CREATED");

        // Save order to PostgreSQL
        Order savedOrder = repository.save(order);

        // Send order ID to Redis queue
        queueService.sendOrderToQueue(savedOrder.getId().toString());

        System.out.println("Order pushed to Redis queue: " + savedOrder.getId());

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public void updateOrderStatus(Long id, String status) {

        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        repository.save(order);

        System.out.println("Order status updated: " + id + " -> " + status);
    }
}