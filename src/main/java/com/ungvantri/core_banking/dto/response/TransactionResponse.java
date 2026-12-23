package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.TransactionStatus;
import com.ungvantri.core_banking.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
public class TransactionResponse {
    private String referenceId;
    private TransactionType type;
    private TransactionStatus status;
    private String sourceAccountNumber;
    private String destinationAccountNumber;
    private BigDecimal amount;
    private BigDecimal feeAmount;
    private CurrencyCode currency;
    private String description;
    private LocalDateTime executedAt;
}
