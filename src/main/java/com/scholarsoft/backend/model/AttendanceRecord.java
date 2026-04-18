package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_records")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AttendanceRecord extends BaseEntity {

    private java.util.UUID studentId;
    private String month;
    private Integer totalDays;
    private Integer present;
    private Integer absent;
    private Integer percentage;
}
