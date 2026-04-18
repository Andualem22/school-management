package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "design_templates")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DesignTemplate extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private TemplateType type;

    @Column(columnDefinition = "TEXT")
    private String layoutJson; // Serialized Canvas state

    private String previewUrl;
    @Builder.Default
    private Boolean isDefault = false;

    public enum TemplateType {
        CERTIFICATE, ID_CARD, REPORT_CARD
    }
}
