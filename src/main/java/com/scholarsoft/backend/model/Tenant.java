package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tenants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String subdomain;

    private String logoUrl;
    private String primaryColor;
    private String secondaryColor;
    
    private String contactEmail;
    private String contactPhone;

    @Builder.Default
    @Column(nullable = false)
    private Boolean isActive = true;

    // Financial Integration (Stripe Connect)
    private String stripeAccountId;

    @Builder.Default
    private Boolean stripeOnboardingComplete = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (isActive == null) isActive = true;
        if (stripeOnboardingComplete == null) stripeOnboardingComplete = false;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
