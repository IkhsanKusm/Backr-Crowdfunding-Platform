package com.project.backr.controller;

import com.project.backr.dto.transaction.PaymentResponse;
import com.project.backr.dto.transaction.SubscriptionRequest;
import com.project.backr.dto.transaction.SupportRequest;
import com.project.backr.service.PaymentService;
import com.project.backr.dto.transaction.PaymentNotificationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
//@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    // Constructor injection
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/support/subscribe")
    public ResponseEntity<PaymentResponse> createSubscriptionPayment(@RequestBody SubscriptionRequest request) {
        PaymentResponse paymentResponse = paymentService.createSubscriptionPayment(request);
        return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
    }

    // Endpoint untuk donasi (Tip) bisa ditambahkan di sini dengan logika serupa
    @PostMapping("/support/tip")
    public ResponseEntity<PaymentResponse> createDonationPayment(@RequestBody SupportRequest request) {
        PaymentResponse paymentResponse = paymentService.createDonationPayment(request);
        return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
    }

    @PostMapping("/notification")
    public ResponseEntity<String> handleNotification(@RequestBody PaymentNotificationRequest request) {
        paymentService.handlePaymentNotification(request);
        return ResponseEntity.ok("Notification handled");
    }
}
