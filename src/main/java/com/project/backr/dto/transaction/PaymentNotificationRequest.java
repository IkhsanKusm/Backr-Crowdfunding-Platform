package com.project.backr.dto.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentNotificationRequest {
    @JsonProperty("transaction_status")
    private String transactionStatus;

    @JsonProperty("order_id")
    private String order_id;

    @JsonProperty("payment_type")
    private String paymentType;

    @JsonProperty("gross_amount")
    private String grossAmount;

    @JsonProperty("fraud_status")
    private String fraudStatus;
}
