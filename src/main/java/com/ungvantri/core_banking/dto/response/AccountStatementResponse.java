package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CurrencyCode;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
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
public class AccountStatementResponse {
    private String accountNumber;
    private CurrencyCode currency;
    private LocalDate fromDate;
    private LocalDate toDate;
    private BigDecimal openingBalance;
    private BigDecimal totalCredit;
    private BigDecimal totalDebit;
    private BigDecimal closingBalance;
    private List<LedgerEntryResponse> entries;
}
