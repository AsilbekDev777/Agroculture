package com.company.agriculture.agriculture.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class FarmerSaleResponse {
    private final Long orderId;
    private final String buyerUsername;
    private final Long productId;
    private final String productName;
    private final Integer quantity;
    private final BigDecimal priceAtPurchase;
    private final Instant orderCreatedAt;
    private final String orderStatus;

    public FarmerSaleResponse(Long orderId, String buyerUsername, Long productId, String productName,
                              Integer quantity, BigDecimal priceAtPurchase, Instant orderCreatedAt, String orderStatus) {
        this.orderId = orderId;
        this.buyerUsername = buyerUsername;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
        this.orderCreatedAt = orderCreatedAt;
        this.orderStatus = orderStatus;
    }

    public Long getOrderId() { return orderId; }
    public String getBuyerUsername() { return buyerUsername; }
    public Long getProductId() { return productId; }
    public String getProductName() { return productName; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getPriceAtPurchase() { return priceAtPurchase; }
    public Instant getOrderCreatedAt() { return orderCreatedAt; }
    public String getOrderStatus() { return orderStatus; }
}
