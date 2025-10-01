package com.project.backr.service.impl;

import com.midtrans.Config;
import com.midtrans.Midtrans;
import com.midtrans.httpclient.SnapApi;
import com.midtrans.httpclient.error.MidtransError;
import com.project.backr.dto.transaction.PaymentNotificationRequest;
import com.project.backr.dto.transaction.PaymentResponse;
import com.project.backr.dto.transaction.SubscriptionRequest;
import com.project.backr.dto.transaction.SupportRequest;
import com.project.backr.entity.MembershipTier;
import com.project.backr.entity.Transaction;
import com.project.backr.entity.User;
import com.project.backr.repository.MembershipTierRepository;
import com.project.backr.repository.TransactionRepository;
import com.project.backr.repository.UserRepository;
import com.project.backr.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final MembershipTierRepository tierRepository;

    @Value("${midtrans.server.key}")
    private String midtransServerKey;

    @Override
    public PaymentResponse createDonationPayment(SupportRequest request) {
        // Logika untuk pembayaran donasi (Tip)
        // ... (implementasi serupa dengan subscription) ...
        return null; // Placeholder
    }

    @Override
    public PaymentResponse createSubscriptionPayment(SubscriptionRequest request) {
        // Bagian untuk mendapatkan supporter dan tier tetap sama
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User supporter = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        MembershipTier tier = tierRepository.findById(request.getTierId())
                .orElseThrow(() -> new RuntimeException("Tier not found"));

        // 1. Buat dan simpan transaksi di database kita
        Transaction transaction = Transaction.builder()
                .supporter(supporter)
                .creator(tier.getCreator())
                .tier(tier)
                .amount(tier.getPrice())
                .status("PENDING")
                .build();
        transactionRepository.saveAndFlush(transaction);

        // 2. Siapkan detail untuk dikirim ke Midtrans
        Map<String, Object> transactionDetails = new HashMap<>();
        transactionDetails.put("order_id", transaction.getId());
        transactionDetails.put("gross_amount", transaction.getAmount());

        Map<String, Object> params = new HashMap<>();
        params.put("transaction_details", transactionDetails);

        try {
            // 3. Konfigurasi Midtrans secara statis dengan Server Key Anda
            Midtrans.serverKey = midtransServerKey;
            Midtrans.isProduction = false; // Set false untuk lingkungan Sandbox

            // 4. Panggil API Midtrans untuk membuat sesi pembayaran
            String redirectUrl = SnapApi.createTransactionRedirectUrl(params);

            // 5. Simpan redirectUrl ke transaksi kita
            transaction.setRedirectUrl(redirectUrl);
            transactionRepository.save(transaction);

            // 6. Kembalikan response
            return PaymentResponse.builder()
                    .transactionId(transaction.getId())
                    .redirectUrl(redirectUrl)
                    .build();

        } catch (MidtransError e) {
            throw new RuntimeException("Midtrans Error: ".concat(e.getMessage()));
        }
    }

    @Override
    @Transactional
    public void handlePaymentNotification(PaymentNotificationRequest request) {
        Transaction transaction = transactionRepository.findById(request.getOrder_id())
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if ("settlement".equalsIgnoreCase(request.getTransactionStatus()) || "capture".equalsIgnoreCase(request.getTransactionStatus())) {
            transaction.setStatus("SUCCESS");
            // Di sini Anda bisa menambahkan logika lain,
            // misalnya, mengaktifkan status langganan pengguna
        } else {
            transaction.setStatus("FAILED");
        }
        transactionRepository.save(transaction);
    }
}