package com.example.demo.Others;

import java.math.BigDecimal;

public class PaymentCalculator {
    public BigDecimal add(
            BigDecimal amount1,
            BigDecimal amount2) {

        return amount1.add(amount2);
    }

    public boolean isValidAmount(BigDecimal amount) {

        return amount != null
                && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean validateAmount(BigDecimal amount) {

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Amount cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount can't be zero or negative");
        }

        return true;
    }
}
