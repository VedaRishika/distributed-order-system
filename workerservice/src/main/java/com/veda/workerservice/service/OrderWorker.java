package com.veda.workerservice.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//@Service
public class OrderWorker {

    private final StringRedisTemplate redisTemplate;
    private final RestTemplate restTemplate = new RestTemplate();

    public OrderWorker(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Scheduled(fixedDelay = 3000)
    public void processOrders() {

        String orderId = redisTemplate.opsForList().rightPop("orderQueue");

        if (orderId == null) {
            return;
        }

        System.out.println("Processing order: " + orderId);

        try {

            updateStatus(orderId, "PROCESSING");

            Thread.sleep(2000);

            if (Math.random() < 0.2) {
                throw new RuntimeException("Random failure");
            }

            updateStatus(orderId, "COMPLETED");

            System.out.println("Order completed: " + orderId);

        } catch (Exception e) {

            System.out.println("Order failed: " + orderId);

            redisTemplate.opsForList().leftPush("retryQueue", orderId);
        }
    }

    private void updateStatus(String orderId, String status) {

        String url = "http://localhost:8080/orders/" + orderId + "/status?status=" + status;

        restTemplate.put(url, null);
    }
}