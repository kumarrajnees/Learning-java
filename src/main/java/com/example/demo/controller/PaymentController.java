package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.service.PaymentService;

import jakarta.validation.Valid;

/*
Technically, @RestController combines:
- @Controller
- @ResponseBody
Without @ResponseBody, a traditional MVC controller can return a view name instead of JSON.

5. Request mapping annotations
These annotations connect HTTP methods and URL paths to Java methods.
Annotation	HTTP method
@GetMapping	GET
@PostMapping	POST
@PutMapping	PUT
@PatchMapping	PATCH
@DeleteMapping	DELETE


Annotation	Data comes from
@RequestBody	JSON request body
@PathVariable	URL path
@RequestParam	URL query string
*/

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(
            @Valid @RequestBody PaymentRequest request) {

        PaymentResponse response = paymentService.createPayment(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getAllPayments() {

        return ResponseEntity.ok(
                paymentService.getAllPayments());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponse> updatePayment(
            @PathVariable String id, @Valid @RequestBody PaymentRequest request) {

        PaymentResponse response = paymentService.updetePayment(request, id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(
            @PathVariable String id) {

        // return paymentService.getPaymentById(id)
        // .map(ResponseEntity::ok)
        // .orElseGet(() -> ResponseEntity.notFound().build());

        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }
}
