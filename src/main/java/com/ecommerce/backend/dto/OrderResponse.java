package com.ecommerce.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ecommerce.backend.model.OrderItem;
import com.ecommerce.backend.model.Payment;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private String id;
    private String userId;
    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItem> items;
    private Payment payment;
}
