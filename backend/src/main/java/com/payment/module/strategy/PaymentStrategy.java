package com.payment.module.strategy;

import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;

public interface PaymentStrategy {

    /**
     *
     * @param request Payment details
     * @return Payment result
     */
    PaymentResponse processPayment(PaymentRequest request);

    /**
     * Get provider name (for logging/debugging)
     * @return Provider name (e.g., "Stripe", "PayPal"
     */
    String getProviderName();
}
