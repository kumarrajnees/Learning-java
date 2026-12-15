package com.example.demo;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.exception.PaymentNotFoundException;
import com.example.demo.model.Payment;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.PaymentService;
import java.util.UUID;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;
    @InjectMocks
    private PaymentService paymentService;

    @Test
    void shouldCreatePaymentSuccessfully() {

        // Arrange
        PaymentRequest request = new PaymentRequest(
                "CUST-101",
                new BigDecimal("1500.00"),
                "INR",
                "UPI");

        // Return the same entity that the service sends to save().
        when(paymentRepository.save(any(Payment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        PaymentResponse response = paymentService.createPayment(request);

        // Assert
        assertNotNull(response);

        // Verify that a valid UUID was generated.
        assertDoesNotThrow(
                () -> UUID.fromString(response.transactionId()));

        assertEquals("CUST-101", response.customerId());
        assertEquals(0,
                new BigDecimal("1500.00")
                        .compareTo(response.amount()));
        assertEquals("INR", response.currency());
        assertEquals("UPI", response.paymentMethod());
        assertEquals("SUCCESS", response.status());

        verify(paymentRepository, times(1))
                .save(any(Payment.class));
    }

    @Test
    void shouldSaveCorrectPaymentDetails() {

        // Arrange
        PaymentRequest request = new PaymentRequest(
                "CUST-102",
                new BigDecimal("2500.00"),
                "INR",
                "CARD");

        when(paymentRepository.save(any(Payment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        paymentService.createPayment(request);

        // Assert
        ArgumentCaptor<Payment> captor = ArgumentCaptor.forClass(Payment.class);

        verify(paymentRepository).save(captor.capture());

        Payment savedPayment = captor.getValue();

        assertNotNull(savedPayment.getTransactionId());

        assertDoesNotThrow(
                () -> UUID.fromString(savedPayment.getTransactionId()));

        assertEquals("CUST-102", savedPayment.getCustomerId());

        assertEquals(
                0,
                new BigDecimal("2500.00")
                        .compareTo(savedPayment.getAmount()));

        assertEquals("INR", savedPayment.getCurrency());
        assertEquals("CARD", savedPayment.getPaymentMethod());
        assertEquals("SUCCESS", savedPayment.getStatus());
    }

    @Test
    void shouldPropagateRepositoryFailure() {

        // Arrange
        PaymentRequest request = new PaymentRequest(
                "CUST-103",
                new BigDecimal("3000.00"),
                "INR",
                "UPI");

        when(paymentRepository.save(any(Payment.class)))
                .thenThrow(new RuntimeException("Database unavailable"));

        // Act + Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> paymentService.createPayment(request));

        assertEquals("Database unavailable", exception.getMessage());

        verify(paymentRepository, times(1))
                .save(any(Payment.class));
    }

    @Test
    void shouldReturnAllTransaction() {

        // Arrange
        Payment payment1 = new Payment(
                "TXN-101",
                "CUST-101",
                new BigDecimal("1000.00"),
                "INR",
                "UPI",
                "SUCCESS");

        Payment payment2 = new Payment(
                "TXN-102",
                "CUST-102",
                new BigDecimal("2000.00"),
                "INR",
                "CARD",
                "SUCCESS");

        when(paymentRepository.findAll())
                .thenReturn(List.of(payment1, payment2));

        List<PaymentResponse> list = paymentService.getAllPayments();

        assertNotNull(list);
        assertEquals(2, list.size());
        verify(paymentRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnNoTransaction() {

        when(paymentRepository.findAll())
                .thenReturn(List.of());

        // Act
        List<PaymentResponse> responses = paymentService.getAllPayments();

        // Assert
        assertNotNull(responses);
        assertTrue(responses.isEmpty());

        verify(paymentRepository, times(1)).findAll();
    }

    @Test
    void shouldPropagateExceptionWhenRepositoryFails() {

        // Arrange
        when(paymentRepository.findAll())
                .thenThrow(new RuntimeException("Database unavailable"));

        // Act + Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> paymentService.getAllPayments());

        assertEquals("Database unavailable", exception.getMessage());

        verify(paymentRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnPaymentWhenTransactionExists() {

        // Arrange
        String transactionId = "TXN-101";

        Payment expectedPayment = new Payment();

        when(paymentRepository.findById(transactionId))
                .thenReturn(Optional.of(expectedPayment));

        // Act
        Payment actualPayment = paymentService.findPayment(transactionId);

        // Assert
        assertNotNull(actualPayment);

        assertSame(expectedPayment, actualPayment);

        verify(paymentRepository, times(1))
                .findById(transactionId);
    }

    @Test
    void shouldThrowExceptionWhenPaymentDoesNotExist() {

        // Arrange
        String transactionId = "TXN-999";

        when(paymentRepository.findById(transactionId))
                .thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(
                PaymentNotFoundException.class,
                () -> paymentService.findPayment(transactionId));

        verify(paymentRepository, times(1))
                .findById(transactionId);
    }
}
