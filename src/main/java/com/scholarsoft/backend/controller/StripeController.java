package com.scholarsoft.backend.controller;

import com.scholarsoft.backend.service.StripeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/stripe")
@CrossOrigin(origins = "*")
public class StripeController {

    private final StripeService stripeService;

    public StripeController(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @PostMapping("/onboarding/init")
    public ResponseEntity<Map<String, String>> initOnboarding(@RequestBody Map<String, String> request) {
        UUID tenantId = UUID.fromString(request.get("tenantId"));
        return ResponseEntity.ok(stripeService.initiateOnboarding(tenantId));
    }

    @PostMapping("/onboarding/complete")
    public ResponseEntity<Void> completeOnboarding(@RequestBody Map<String, String> request) {
        UUID tenantId = UUID.fromString(request.get("tenantId"));
        stripeService.completeOnboarding(tenantId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/checkout/create")
    public ResponseEntity<Map<String, String>> createCheckout(@RequestBody Map<String, String> request) {
        UUID invoiceId = UUID.fromString(request.get("invoiceId"));
        UUID tenantId = UUID.fromString(request.get("tenantId"));
        return ResponseEntity.ok(stripeService.createCheckoutSession(invoiceId, tenantId));
    }
}
