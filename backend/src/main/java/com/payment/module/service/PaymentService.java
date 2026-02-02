package com.payment.module.service;

import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;
import com.payment.module.mapper.TransactionMapper;
import com.payment.module.model.Transaction;
import com.payment.module.model.TransactionStatus;
import com.payment.module.repository.TransactionRepository;
import com.payment.module.strategy.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {

    private final Map<String, PaymentStrategy> strategies;
    private final TransactionRepository transactionRepository;

    /**
     * Process payment using Strategy Pattern
     * Flow:
     * 1. Select strategy based on paymentMethod
     * 2. Call strategy.processPayment()
     * 3. Save transaction to database
     * 4. Return response
     */
    public PaymentResponse processPayment(PaymentRequest request){
        log.info("📥 Processing payment: {} via {}",
                request.amount(), request.paymentMethod());

        //Step 1: Select strategy
        PaymentStrategy strategy = strategies.get(request.paymentMethod());

        if(strategy == null){
            log.error("❌ Unknown payment method: {}", request.paymentMethod());
            return TransactionMapper.toResponse(
                    false,
                     null,
                    TransactionStatus.FAILED.name(),
                    "Unknown payment method: " + request.paymentMethod(),
                    request.paymentMethod()
            );
        }

        log.info("🎯 Selected strategy: {}", strategy.getProviderName());

        //Step 2: Process payment with selected strategy
        PaymentResponse response = strategy.processPayment(request);

        //Step 3: Save to database
        Transaction transaction = TransactionMapper.toEntity(request, response);
        transactionRepository.save(transaction);

        log.info("💾 Transaction saved to database: {}", transaction.getId());

        //Step 4: return response
        return TransactionMapper.toResponse(
                true,
                "Transaction successful",
                transaction
        );
    }
}
