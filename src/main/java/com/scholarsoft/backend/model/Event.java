package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Event extends BaseEntity {


    private String title;
    @Lob
    private String description;
    private String category;
    private String day;
    private String month;
    private String time;
    private String location;
    private String status;
    private String statusColor;
    private Integer registeredCount;

    // Boolean flags
    private Boolean isPublic;
    private Boolean requiresRegistration;
    private Boolean isFree;
    private Boolean isVirtual;
    private Boolean isRecurring;
    private Boolean isCancelled;

}
