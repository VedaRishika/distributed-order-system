package com.veda.workerservice.service;

import com.veda.workerservice.model.Order;
import com.veda.workerservice.repository.OrderRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    private final StringRedisTemplate redisTemplate;
    private final OrderRepository repository;
    private final InventoryServiceClient inventoryServiceClient;

    public OrderConsumer(
            StringRedisTemplate redisTemplate,
            OrderRepository repository,
            InventoryServiceClient inventoryServiceClient
    ) {
        this.redisTemplate = redisTemplate;
        this.repository = repository;
        this.inventoryServiceClient = inventoryServiceClient;
    }

    @Scheduled(fixedRate = 5000)
    public void consumeOrders() {

        String orderId =
                redisTemplate.opsForList()
                        .rightPop("orderQueue");

        if (orderId != null) {

            System.out.println("Processing order: " + orderId);

            Order order =
                    repository.findById(Long.parseLong(orderId))
                            .orElse(null);

            if (order != null) {

                try {

                    String inventoryResult =
                            inventoryServiceClient.reserveInventory(
                                    order.getProductId()
                            );

                    order.setInventoryStatus(inventoryResult);

                    if ("RESERVED".equals(inventoryResult)) {
                        order.setStatus("COMPLETED");
                    } else {
                        order.setStatus("FAILED");
                    }

                    System.out.println(
                            "Inventory result for order "
                                    + orderId
                                    + ": "
                                    + inventoryResult
                    );

                } catch (Exception e) {

                    System.out.println(
                            "Inventory Service unavailable for order "
                                    + orderId
                    );

                    order.setStatus("FAILED");
                    order.setInventoryStatus("ERROR");

                    e.printStackTrace();
                }

                repository.save(order);
            }
        }
    }
}