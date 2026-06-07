package com.veda.workerservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String status;
    private String inventoryStatus;
    private Long productId;

    public Order() {}

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getInventoryStatus() {
    return inventoryStatus;
}

public void setInventoryStatus(String inventoryStatus) {
    this.inventoryStatus = inventoryStatus;
}
public Long getProductId() {
    return productId;
}

public void setProductId(Long productId) {
    this.productId = productId;
}
}