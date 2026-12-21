package com.ungvantri.core_banking.entity;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.TransactionStatus;
import com.ungvantri.core_banking.enums.TransactionType;
import com.ungvantri.core_banking.enums.TransferChannel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_id", nullable = false, unique = true, length = 40)
    private String referenceId;

    @Column(name = "idempotency_key", nullable = false, unique = true)
    private UUID idempotencyKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionStatus status;

    @Column(name = "source_account_number", length = 24)
    private String sourceAccountNumber;

    @Column(name = "destination_account_number", length = 34)
    private String destinationAccountNumber;

    @Column(name = "destination_bank_code", length = 20)
    private String destinationBankCode;

    @Column(name = "beneficiary_name", length = 120)
    private String beneficiaryName;

    @Enumerated(EnumType.STRING)
    @Column(name = "transfer_channel", length = 20)
    private TransferChannel transferChannel;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(name = "fee_amount", nullable = false, precision = 19, scale = 4)
    @Builder.Default
    private BigDecimal feeAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private CurrencyCode currency;

    @Column(length = 255)
    private String description;

    @Column(name = "original_reference_id", length = 40)
    private String originalReferenceId;

    @Column(name = "reversal_reason", length = 255)
    private String reversalReason;

    @Column(name = "executed_at", nullable = false)
    private LocalDateTime executedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
