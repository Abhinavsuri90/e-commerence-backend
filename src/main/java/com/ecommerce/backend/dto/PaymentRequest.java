package com.ecommerce.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
public class PaymentRequest {
    @NotNull(message = "Order ID is required")
    private String orderId;
    
    @Positive(message = "Amount must be positive")
    private Double amount;
}
