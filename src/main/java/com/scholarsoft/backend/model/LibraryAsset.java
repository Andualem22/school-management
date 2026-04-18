package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "library_assets")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LibraryAsset extends BaseEntity {

    private String title;
    private String category;
    private String author;
    private String publisher;
    private String isbn;
    private String edition;
    private Integer year;
    @Lob
    private String description;
    private String location;
    private String status;
    private Integer copies;
    @Column(precision = 10, scale = 2)
    private BigDecimal price;
    private String coverImage;
    private LocalDate acquisitionDate;
    private String callNumber;
    private String barcode;
    private String language;
    private Integer pages;
    private String subjects;
    private String notes;

    // Boolean flags
    private Boolean isDigital;
    private Boolean isRestricted;
    private Boolean isReferenceOnly;
    private Boolean canBorrow;
    private Boolean hasEBook;
}
