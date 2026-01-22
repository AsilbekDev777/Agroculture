package com.company.agriculture.agriculture.dto;

import java.math.BigDecimal;

public class ProductResponse {
    private final Long id;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final Integer stock;
    private final Long farmerId;        // NEW
    private final String farmerUsername; // NEW

    public ProductResponse(Long id, String name, String description, BigDecimal price, Integer stock,
                           Long farmerId, String farmerUsername) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.farmerId = farmerId;
        this.farmerUsername = farmerUsername;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public Integer getStock() { return stock; }
    public Long getFarmerId() { return farmerId; }
    public String getFarmerUsername() { return farmerUsername; }
}
