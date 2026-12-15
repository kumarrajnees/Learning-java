package com.example.demo.Others;

import org.springframework.stereotype.Component;

@Component
public class CardPaymentProcessor implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
