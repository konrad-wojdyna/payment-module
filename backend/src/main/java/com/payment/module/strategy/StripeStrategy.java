package com.payment.module.strategy;

import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;
import com.payment.module.mapper.TransactionMapper;
import com.payment.module.model.TransactionStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("stripe")
public class StripeStrategy implements PaymentStrategy{

    private static final String PROVIDER_NAME="stripe";

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("🟪 Processing STRIPE payment (FAKE): ${}", request.amount());

        String fakeTransactionId = "STRIPE_FAKE_" + System.currentTimeMillis();

        log.info("✅ Stripe payment successful (FAKE): {}", fakeTransactionId);

        return TransactionMapper.toResponse(
                true,
                fakeTransactionId,
                TransactionStatus.COMPLETED.name(),
                "Payment processed successfully via Stripe (FAKE)",
                PROVIDER_NAME
        );
    }

    @Override
    public String getProviderName() {
        return PROVIDER_NAME;
    }
}
