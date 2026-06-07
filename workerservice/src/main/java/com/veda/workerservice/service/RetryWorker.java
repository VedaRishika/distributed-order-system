package com.veda.workerservice.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

//@Service
public class RetryWorker {

    private final StringRedisTemplate redisTemplate;

    public RetryWorker(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    public void retryOrders() {

        String orderId = redisTemplate.opsForList().rightPop("retryQueue");

        if (orderId == null) {
            return;
        }

        try {

            System.out.println("Retrying order: " + orderId);

            // simulate retry failure
            if (Math.random() < 0.5) {
                throw new RuntimeException("Retry failed");
            }

            System.out.println("Retry succeeded: " + orderId);

        } catch (Exception e) {

            System.out.println("Moved to dead letter queue: " + orderId);

            redisTemplate.opsForList().leftPush("deadLetterQueue", orderId);
        }
    }
}