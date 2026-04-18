package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Notification extends BaseEntity {

    private java.util.UUID userId;
    private String type;
    private String title;
    @Lob
    private String message;
    private String icon;
    private String color;
    private Boolean isRead;
    private String link;

    @PrePersist
    @Override
    protected void onCreate() {
        super.onCreate();
        if (isRead == null) isRead = false;
    }
}
