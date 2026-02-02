package com.payment.module.dto.response;

public record PaymentResponse(
        boolean success,
        String transactionId,
        String status,
        String message,
        String paymentMethod
) {
}
