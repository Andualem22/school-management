package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "professor_education")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ProfessorEducation extends BaseEntity {

    private java.util.UUID professorId;
    private String degree;
    private String institution;
    private Integer year;
    private String specialization;

}
