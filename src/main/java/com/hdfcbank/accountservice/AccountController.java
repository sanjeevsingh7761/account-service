package com.hdfcbank.accountservice;

import com.hdfcbank.logging.core.LogHelper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccountController {

    private final RestTemplate restTemplate;


    public AccountController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/openAccount")
    public ResponseEntity<?> openAccount(@RequestBody Map<String, String> payload) {
        String customerId = payload.getOrDefault("customerId", "UNKNOWN");

        // Business-level start transaction
        LogHelper.logTransaction(customerId, "AccountOpening", "STARTED", Map.of("receivedPayload", "yes"));

        try {
            // Example downstream call to simulate PAN/Aadhaar check — will be logged by the interceptor
            restTemplate.getForObject("https://httpbin.org/status/200", String.class);

            // Business-level success
            LogHelper.logTransaction(customerId, "AccountOpening", "SUCCESS", Map.of("accountNo", "100200300"));
            return ResponseEntity.ok(Map.of("status", "SUCCESS", "accountNo", "100200300"));
        } catch (Exception e) {
            LogHelper.logApplication("ERROR", "Failed to open account", e);
            LogHelper.logDropped("downstream-failure", payload);
            return ResponseEntity.status(500).body(Map.of("status", "FAILED"));
        }
    }
}
