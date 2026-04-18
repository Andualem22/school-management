package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "design_assets")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DesignAsset extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String assetUrl;
    
    @Enumerated(EnumType.STRING)
    private AssetType type; // LOGO, SEAL, BACKGROUND, FONT

    public enum AssetType {
        LOGO, SEAL, BACKGROUND, FONT
    }
}
