package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "emails")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Email extends BaseEntity {


    private String sender;
    private String avatar;
    private String subject;
    private String preview;
    @Lob
    private String content;
    private String date;
    private String label;
    private String labelColor;
    private String folder;
    private Boolean unread;
    private Boolean attachment;
    private Boolean starred;
    private Boolean isSpam;
    private Boolean isDraft;

}
