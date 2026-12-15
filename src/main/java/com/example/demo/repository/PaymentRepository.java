package com.example.demo.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, String> {
    List<Payment> findByCustomerId(String customerId);

    List<Payment> findByStatus(String status);

    List<Payment> findByAmountGreaterThan(BigDecimal amount);

    // public Page<Payment> findAll(Pageable pageable);
}
