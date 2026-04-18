package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "publications")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Publication extends BaseEntity {

    private java.util.UUID professorId;
    private String title;
    private String journal;
    private Integer year;
    @Lob
    private String summary;
    private Integer citations;
    private String tag;
    private String doi;

}
