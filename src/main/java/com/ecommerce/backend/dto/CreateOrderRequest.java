package com.ecommerce.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class CreateOrderRequest {
    @NotNull(message = "User ID is required")
    private String userId;
}
