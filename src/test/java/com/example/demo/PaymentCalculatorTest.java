package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.example.demo.Others.PaymentCalculator;

public class PaymentCalculatorTest {
    @Test
    void shouldAddTwoPaymentAmounts() {

        // Arrange
        PaymentCalculator calculator = new PaymentCalculator();

        BigDecimal amount1 = new BigDecimal("1000");
        BigDecimal amount2 = new BigDecimal("500");

        // Act
        BigDecimal result = calculator.add(amount1, amount2);

        // Assert
        assertEquals(
                new BigDecimal("1500"),
                result);
    }

    @Test
    void shouldRejectZeroAmount() {

        PaymentCalculator calculator = new PaymentCalculator();

        boolean result = calculator.isValidAmount(
                BigDecimal.ZERO);

        assertFalse(result);
    }

    @Test
    void shouldAcceptPositiveAmount() {

        PaymentCalculator calculator = new PaymentCalculator();

        boolean result = calculator.isValidAmount(
                new BigDecimal("100"));

        assertTrue(result);
    }

    @Test
    void shouldRejectNegativeAmount() {

        PaymentCalculator calculator = new PaymentCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.validateAmount(
                        new BigDecimal("-100")));
    }
}
