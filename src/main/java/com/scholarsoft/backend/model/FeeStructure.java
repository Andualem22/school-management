package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "fee_structures")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FeeStructure extends BaseEntity {

    @Column(nullable = false)
    private String name; // e.g. "Fall 2026 Tuition", "Physics Lab Fee"

    @Column(nullable = false)
    private String category; // e.g. "TUITION", "LAB", "SPORTS", "OTHER"

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    private String frequency; // e.g. "ONCE", "SEMESTER", "ANNUAL"

    // Optional targeting
    private String academicYear;
    private String program; // If fee is specific to a program (e.g. "Computer Science")
    
    @Builder.Default
    @Column(nullable = false)
    private Boolean isMandatory = true;
}
