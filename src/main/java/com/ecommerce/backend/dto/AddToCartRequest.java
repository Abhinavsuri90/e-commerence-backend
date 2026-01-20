package com.ecommerce.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
public class AddToCartRequest {
    @NotNull(message = "User ID is required")
    private String userId;
    
    @NotNull(message = "Product ID is required")
    private String productId;
    
    @Positive(message = "Quantity must be positive")
    private Integer quantity;
}
