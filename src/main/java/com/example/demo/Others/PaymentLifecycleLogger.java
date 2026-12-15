package com.example.demo.Others;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class PaymentLifecycleLogger {
    public PaymentLifecycleLogger() {
        System.out.println("1. Constructor executed");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("2. PostConstruct executed");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("3. PreDestroy executed");
    }

}
