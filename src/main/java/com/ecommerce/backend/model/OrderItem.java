package com.ecommerce.backend.model;

import lombok.Data;

@Data
public class OrderItem {
    private String productId;
    private String productName;
    private Integer quantity;
    private Double price;
}
