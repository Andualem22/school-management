package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "course_materials")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CourseMaterial extends BaseEntity {

    private java.util.UUID courseId;
    private String title;
    @Lob
    private String description;
    private String type;
    private String icon;
    private String color;
    private String date;
    private String size;

}
