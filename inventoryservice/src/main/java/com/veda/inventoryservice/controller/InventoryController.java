package com.veda.inventoryservice.controller;

import com.veda.inventoryservice.model.Inventory;
import com.veda.inventoryservice.repository.InventoryRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(
            InventoryRepository repository
    ) {
        this.repository = repository;
    }

    @PostMapping("/reserve/{productId}")
    public String reserveInventory(
            @PathVariable Long productId
    ) {

        Optional<Inventory> optional =
                repository.findById(productId);

        if (optional.isEmpty()) {

            return "OUT_OF_STOCK";
        }

        Inventory inventory = optional.get();

        if (inventory.getQuantity() <= 0) {

            return "OUT_OF_STOCK";
        }

        inventory.setQuantity(
                inventory.getQuantity() - 1
        );

        repository.save(inventory);

        System.out.println(
                "Inventory RESERVED for product: "
                        + productId
        );

        return "RESERVED";
    }
}