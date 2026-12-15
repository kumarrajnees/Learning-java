package com.example.demo.dto;

import java.math.BigDecimal;

public record PaymentResponse(String transactionId,
        String customerId,
        BigDecimal amount,
        String currency,
        String paymentMethod,
        String status) {

}
