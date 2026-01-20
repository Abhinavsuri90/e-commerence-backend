package com.ecommerce.backend.controller;

import com.ecommerce.backend.dto.ApiResponse;
import com.ecommerce.backend.dto.PaymentWebhookRequest;
import com.ecommerce.backend.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/webhooks")
@RequiredArgsConstructor
public class PaymentWebhookController {
    private final PaymentService paymentService;
    
    @PostMapping("/payment")
    public ResponseEntity<ApiResponse> handlePaymentWebhook(@RequestBody PaymentWebhookRequest request) {
        log.info("Received payment webhook: {}", request);
        
        try {
            String result = paymentService.handlePaymentWebhook(request);
            return ResponseEntity.ok(new ApiResponse(result));
        } catch (Exception e) {
            log.error("Error processing webhook", e);
            return ResponseEntity.ok(new ApiResponse("Webhook received but processing failed: " + e.getMessage()));
        }
    }
}
