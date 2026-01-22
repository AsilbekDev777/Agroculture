package com.company.agriculture.agriculture.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class OrderResponse {
    public record Item(Long productId, String productName, Integer quantity, BigDecimal priceAtPurchase) {}

    private final Long id;
    private final String status;
    private final Instant createdAt;
    private final List<Item> items;

    public OrderResponse(Long id, String status, Instant createdAt, List<Item> items) {
        this.id = id; this.status = status; this.createdAt = createdAt; this.items = items;
    }

    public Long getId() { return id; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public List<Item> getItems() { return items; }
}
