package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "integration_configs")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class IntegrationConfig extends BaseEntity {

    @Column(nullable = false)
    private String provider; // e.g., GOOGLE_CLASSROOM, ZOOM, SENDGRID

    @Column(columnDefinition = "TEXT")
    private String apiKey;

    @Column(columnDefinition = "TEXT")
    private String apiSecret;

    private String webhookUrl;
    
    @Builder.Default
    @Column(nullable = false)
    private Boolean isEnabled = false;

    // OAuth Fields (If applicable)
    private String oauthToken;
    private String refreshToken;
}
