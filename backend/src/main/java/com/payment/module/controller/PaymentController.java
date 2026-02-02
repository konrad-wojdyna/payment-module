package com.payment.module.controller;


import com.payment.module.dto.request.PaymentRequest;
import com.payment.module.dto.response.PaymentResponse;
import com.payment.module.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * POST /api/payments/process
     *
     * Request body:
     * {
     *   "amount": 99.99,
     *   "paymentMethod": "stripe",  // or "paypal"
     *   "currency": "PLN"
     * }
     */
    @PostMapping("/process")
    public ResponseEntity<PaymentResponse> processPayment(
            @Valid @RequestBody PaymentRequest request
            ){
        log.info("🌐 API: POST /api/payments/process - {}", request);
        PaymentResponse response = paymentService.processPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health(){
        return ResponseEntity.ok("Payment API is running!");
    }
}
