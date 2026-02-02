package com.payment.module.repository;


import com.payment.module.model.Transaction;
import com.payment.module.model.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByPaymentMethod(String paymentMethod);

    List<Transaction> findByStatus(TransactionStatus status);

    Transaction findByTransactionId(String transactionId);

}
