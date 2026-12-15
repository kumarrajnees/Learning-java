package com.example.demo.service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.exception.PaymentNotFoundException;
import com.example.demo.model.Payment;
import com.example.demo.repository.PaymentRepository;

@Service
@Transactional(readOnly = true)

public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    private final ConcurrentHashMap<String, Payment> payments = new ConcurrentHashMap<>();

    @Transactional
    public PaymentResponse createPayment(PaymentRequest request) {

        String transactionId = UUID.randomUUID().toString();

        Payment payment = new Payment(
                transactionId,
                request.customerId(),
                request.amount(),
                request.currency(),
                request.paymentMethod(),
                "SUCCESS");

        Payment savedPayment = paymentRepository.save(payment);

        return toResponse(savedPayment);
    }

    public Payment findPayment(String transactionId) {

        return paymentRepository.findById(transactionId)
                .orElseThrow(
                        () -> new PaymentNotFoundException(transactionId));
    }

    public List<PaymentResponse> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> getAllPaymentsPaged(Pageable pageable) {
        return paymentRepository.findAll(pageable).map(this::toResponse);
    }

    public PaymentResponse updetePayment(PaymentRequest request, String id) {

        if (payments.get(id) == null) {
            throw new PaymentNotFoundException(id);
        }

        Payment payment = new Payment(
                id,
                request.customerId(),
                request.amount(),
                request.currency(),
                request.paymentMethod(),
                "UPDATED");

        payments.put(id, payment);

        return toResponse(payment);
    }

    public PaymentResponse getPaymentById(String id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(
                        "Payment not found: " + id));

        return toResponse(payment);
    }

    // Retrieve payments by status
    public List<PaymentResponse> getPaymentsByStatus(String status) {

        return paymentRepository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getTransactionId(),
                payment.getCustomerId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getPaymentMethod(),
                payment.getStatus());
    }

}

// OLD mechanism
// public class PaymentService {

// private final ConcurrentHashMap<String, Payment> payments = new
// ConcurrentHashMap<>();

// public PaymentResponse createPayment(PaymentRequest request) {

// String transactionId = UUID.randomUUID().toString();

// Payment payment = new Payment(
// transactionId,
// request.customerId(),
// request.amount(),
// request.currency(),
// request.paymentMethod(),
// "SUCCESS");

// // payments.put(transactionId, payment);

// return toResponse(payment);
// }

// public List<PaymentResponse> getAllPayments() {

// return payments.values()
// .stream()
// .map(this::toResponse)
// .toList();
// }

// public PaymentResponse updetePayment(PaymentRequest request, String id) {

// if (payments.get(id) == null) {
// throw new PaymentNotFoundException(id);
// }

// Payment payment = new Payment(
// id,
// request.customerId(),
// request.amount(),
// request.currency(),
// request.paymentMethod(),
// "UPDATED");

// payments.put(id, payment);

// return toResponse(payment);
// }

// // public Optional<PaymentResponse> getPaymentById(String id) {

// // return Optional.ofNullable(payments.get(id))
// // .map(this::toResponse);
// // }
// // Below code handle error at Root level
// public PaymentResponse getPaymentById(String id) {

// Payment payment = payments.get(id);

// if (payment == null) {
// throw new PaymentNotFoundException(id);
// }

// return toResponse(payment);
// }

// private PaymentResponse toResponse(Payment payment) {
// return new PaymentResponse(
// payment.getTransactionId(),
// payment.getCustomerId(),
// payment.getAmount(),
// payment.getCurrency(),
// payment.getPaymentMethod(),
// payment.getStatus());
// }

// }

// Note: An important rule: an explicit matching @Qualifier takes precedence
// over the default @Primary selection.