package com.example.demo.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

// DTO stands for Data Transfer Object.

public record PaymentRequest(
        @NotBlank(message = "Customer Id can't be blank") String customerId,
        @NotNull(message = "Payment amount is required") @DecimalMin(value = "0.0", inclusive = false, message = "Payment amount must be greater than zero") BigDecimal amount,
        @NotBlank(message = "Currency is required") @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a valid three-letter uppercase code") String currency,
        @NotBlank(message = "Payment method is required") @Pattern(regexp = "UPI|CARD|WALLET", message = "Payment method must be UPI, CARD or WALLET") String paymentMethod) {
}
