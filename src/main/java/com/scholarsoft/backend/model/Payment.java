package com.scholarsoft.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Payment extends BaseEntity {

    private java.util.UUID invoiceId;
    private java.util.UUID studentId;
    private java.util.UUID courseId;
    @Column(precision = 10, scale = 2)
    private BigDecimal amount;
    @Column(precision = 10, scale = 2)
    private BigDecimal courseFee;
    @Column(precision = 10, scale = 2)
    private BigDecimal labFee;
    @Column(precision = 10, scale = 2)
    private BigDecimal materialFee;
    private String paymentMethod;
    private String cardLast4;
    private String status;
    @Column(unique = true)
    private String transactionId;
    private String semester;

    // Stripe Specifics
    private String stripePaymentIntentId;
    private String stripeSessionId;
    private String receiptUrl;
}
