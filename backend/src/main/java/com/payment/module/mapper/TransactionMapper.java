package com.payment.module.mapper;

import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;
import com.payment.module.model.Transaction;
import com.payment.module.model.TransactionStatus;

public class TransactionMapper {

    public static PaymentResponse toResponse(boolean success, String message,  Transaction transaction){
        return new PaymentResponse(
                success,
                transaction.getTransactionId(),
                transaction.getStatus().name(),
                message,
                transaction.getPaymentMethod()
        );
    }

    public static PaymentResponse toResponse(boolean success, String transactionId, String status, String message, String paymentMethod){
        return new PaymentResponse(
                success,
                transactionId,
                status,
                message,
                paymentMethod
        );
    }

    public static Transaction toEntity(PaymentRequest request, PaymentResponse response){
        return Transaction.builder()
                .amount(request.amount())
                .currency(request.currency() != null ? request.currency() : "PLN")
                .paymentMethod(request.paymentMethod())
                .transactionId(response.transactionId())
                .status(TransactionStatus.valueOf(response.status()))
                .build();
    }

}
