package com.project.backr.service;

import com.project.backr.dto.transaction.PaymentResponse;
import com.project.backr.dto.transaction.SubscriptionRequest;
import com.project.backr.dto.transaction.SupportRequest;
import com.project.backr.dto.transaction.PaymentNotificationRequest;

public interface PaymentService {
    PaymentResponse createDonationPayment(SupportRequest request);
    PaymentResponse createSubscriptionPayment(SubscriptionRequest request);
    void handlePaymentNotification(PaymentNotificationRequest request);
}
