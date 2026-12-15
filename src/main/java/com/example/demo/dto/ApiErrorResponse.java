package com.example.demo.dto;

import java.time.Instant;
import java.util.Map;

// Centrilaise API error: We want every API error to follow a predictable structure.
/*
{
  "timestamp": "2026-12-12T10:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/payments",
  "validationErrors": {
    "amount": "Payment amount must be greater than zero"
  }
}
*/
public record ApiErrorResponse(Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> validationErrors) {

}
