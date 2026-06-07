package com.veda.orderservice.queue;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderQueueService {

    private final StringRedisTemplate redisTemplate;

    public OrderQueueService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void sendOrderToQueue(String orderId) {

        redisTemplate.opsForList().leftPush("orderQueue", orderId);

    }
}