package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "research_projects")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ResearchProject extends BaseEntity {

    private java.util.UUID professorId;
    private String title;
    private String grantSource;
    private String grantNumber;
    @Column(precision = 12, scale = 2)
    private BigDecimal amount;
    private String period;
    private String status;
    private Integer progress;

}
