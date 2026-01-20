package com.ecommerce.backend.dto;

import lombok.Data;

@Data
public class PaymentWebhookRequest {
    private String event;
    private PaymentPayload payload;
    
    @Data
    public static class PaymentPayload {
        private PaymentEntity payment;
    }
    
    @Data
    public static class PaymentEntity {
        private String id;
        private String orderId;
        private String status;
        private Double amount;
    }
}
