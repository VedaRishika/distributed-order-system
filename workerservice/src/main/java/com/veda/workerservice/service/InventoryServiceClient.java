package com.veda.workerservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class InventoryServiceClient {

    private final WebClient webClient;

    public InventoryServiceClient() {

        this.webClient =
                WebClient.builder()
                        .baseUrl("http://localhost:8082")
                        .build();
    }

    public String reserveInventory(Long orderId) {

        return webClient.post()
                .uri("/inventory/reserve/" + orderId)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}