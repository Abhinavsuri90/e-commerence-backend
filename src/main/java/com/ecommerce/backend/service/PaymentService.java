package com.ecommerce.backend.service;

import com.ecommerce.backend.dto.PaymentRequest;
import com.ecommerce.backend.dto.PaymentResponse;
import com.ecommerce.backend.dto.PaymentWebhookRequest;
import com.ecommerce.backend.model.Order;
import com.ecommerce.backend.model.Payment;
import com.ecommerce.backend.repository.OrderRepository;
import com.ecommerce.backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    
    // Create mock payment - simulates payment gateway
    public PaymentResponse createPayment(PaymentRequest request) {
        // Check order exists
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (!"CREATED".equals(order.getStatus())) {
            throw new RuntimeException("Order must be in CREATED status");
        }
        
        // Generate fake payment ID (looks real)
        String paymentId = "pay_" + UUID.randomUUID().toString().substring(0, 8);
        
        // Save payment
        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setPaymentId(paymentId);
        payment.setStatus("PENDING");
        payment.setCreatedAt(LocalDateTime.now());
        
        paymentRepository.save(payment);
        
        // Auto-trigger webhook after 3 seconds (background task)
        simulatePaymentWebhook(paymentId, request.getOrderId());
        
        // Return response
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(paymentId);
        response.setOrderId(request.getOrderId());
        response.setAmount(request.getAmount());
        response.setStatus("PENDING");
        
        return response;
    }
    
    // Simulate webhook after 3 seconds (runs async)
    private void simulatePaymentWebhook(String paymentId, String orderId) {
        CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(3000); // wait 3 seconds
                
                // Create webhook request
                PaymentWebhookRequest webhook = new PaymentWebhookRequest();
                webhook.setEvent("payment.captured");
                
                PaymentWebhookRequest.PaymentPayload payload = new PaymentWebhookRequest.PaymentPayload();
                PaymentWebhookRequest.PaymentEntity paymentEntity = new PaymentWebhookRequest.PaymentEntity();
                paymentEntity.setId(paymentId);
                paymentEntity.setOrderId(orderId);
                paymentEntity.setStatus("captured");
                payload.setPayment(paymentEntity);
                webhook.setPayload(payload);
                
                // Process it
                handlePaymentWebhook(webhook);
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
    
    // Handle payment webhook
    public String handlePaymentWebhook(PaymentWebhookRequest request) {
        String event = request.getEvent();
        
        if ("payment.captured".equals(event)) {
            String paymentId = request.getPayload().getPayment().getId();
            String orderId = request.getPayload().getPayment().getOrderId();
            
            // Update payment status
            Payment payment = paymentRepository.findByPaymentId(paymentId)
                    .orElseThrow(() -> new RuntimeException("Payment not found"));
            payment.setStatus("SUCCESS");
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);
            
            // Update order status
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));
            order.setStatus("PAID");
            orderRepository.save(order);
            
            return "Payment successful";
            
        } else if ("payment.failed".equals(event)) {
            String paymentId = request.getPayload().getPayment().getId();
            
            Payment payment = paymentRepository.findByPaymentId(paymentId)
                    .orElseThrow(() -> new RuntimeException("Payment not found"));
            payment.setStatus("FAILED");
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);
            
            return "Payment failed";
        }
        
        return "Event received";
    }
}
