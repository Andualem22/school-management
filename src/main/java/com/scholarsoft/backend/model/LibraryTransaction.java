package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "library_transactions")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LibraryTransaction extends BaseEntity {

    private java.util.UUID studentId;
    private java.util.UUID assetId;

    @ManyToOne
    @JoinColumn(name = "assetId", insertable = false, updatable = false)
    private LibraryAsset asset;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    public enum TransactionStatus {
        BORROWED, RETURNED, OVERDUE
    }

    @PrePersist
    protected void onCreate() {
        if (borrowDate == null) borrowDate = LocalDate.now();
        if (dueDate == null) dueDate = LocalDate.now().plusDays(14);
        if (status == null) status = TransactionStatus.BORROWED;
    }
}
