package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.EntryDirection;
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
public class LedgerEntryResponse {
    private Long entryId;
    private String transactionReferenceId;
    private String accountNumber;
    private EntryDirection direction;
    private BigDecimal amount;
    private CurrencyCode currency;
    private BigDecimal balanceAfter;
    private LocalDateTime postedAt;
}
