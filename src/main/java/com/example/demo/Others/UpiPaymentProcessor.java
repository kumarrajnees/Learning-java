package com.example.demo.Others;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // @Primary tells Spring which bean should be preferred when
// multiple beans
// match a single dependency.
public class UpiPaymentProcessor implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {

    }
}
