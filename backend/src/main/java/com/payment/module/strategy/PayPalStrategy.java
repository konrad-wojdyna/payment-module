package com.payment.module.strategy;

import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;
import com.payment.module.mapper.TransactionMapper;
import com.payment.module.model.TransactionStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("paypal")
public class PayPalStrategy implements PaymentStrategy{

    private static final String PROVIDER_NAME = "paypal";

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("🟪 Processing PayPal payment (FAKE): ${}", request.amount());

        String fakeTransactionId = "PAYPAL_FAKE_" + System.currentTimeMillis();

        log.info("✅ PayPal payment successful (FAKE): {}", fakeTransactionId);

        return TransactionMapper.toResponse(
                true,
                fakeTransactionId,
                TransactionStatus.COMPLETED.name(),
                "Payment processed successfully via PayPal (FAKE)",
                PROVIDER_NAME
        );
    }

    @Override
    public String getProviderName() {
        return PROVIDER_NAME;
    }
}
