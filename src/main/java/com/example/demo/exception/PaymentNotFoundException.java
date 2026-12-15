package com.example.demo.exception;

public class PaymentNotFoundException extends RuntimeException {
    public PaymentNotFoundException(String transactionId) {
        super("Payment not found: " + transactionId);
    }
}
