package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Tenant;
import com.scholarsoft.backend.repository.TenantRepository;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class StripeService {

    private final TenantRepository tenantRepository;

    public StripeService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    /**
     * Initializes a mock onboarding flow for a tenant.
     * In a real app, this would use the Stripe SDK to create an Account and AccountLink.
     */
    public Map<String, String> initiateOnboarding(UUID tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        if (tenant.getStripeAccountId() == null) {
            tenant.setStripeAccountId("acct_mock_" + UUID.randomUUID().toString().substring(0, 8));
            tenantRepository.save(tenant);
        }

        // Simulating a Stripe hosted onboarding link
        Map<String, String> response = new HashMap<>();
        response.put("url", "https://connect.stripe.com/setup/s/mock_" + UUID.randomUUID());
        return response;
    }

    /**
     * Completes the mock onboarding.
     */
    public void completeOnboarding(UUID tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
        
        tenant.setStripeOnboardingComplete(true);
        tenantRepository.save(tenant);
    }

    /**
     * Simulates creating a Stripe Checkout Session.
     */
    public Map<String, String> createCheckoutSession(UUID invoiceId, UUID tenantId) {
        // In reality, we'd fetch the invoice amount and use Stripe's Session.create()
        // with transfer_data to the school's account.
        
        Map<String, String> response = new HashMap<>();
        response.put("sessionId", "session_mock_" + UUID.randomUUID());
        response.put("url", "https://checkout.stripe.com/pay/mock_" + UUID.randomUUID());
        return response;
    }
}
