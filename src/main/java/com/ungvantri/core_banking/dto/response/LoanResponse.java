package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.LoanStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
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
public class LoanResponse {
    private Long loanId;
    private Long customerId;
    private BigDecimal principalAmount;
    private BigDecimal outstandingBalance;
    private BigDecimal annualInterestRate;
    private Integer termMonths;
    private CurrencyCode currency;
    private LocalDate nextDueDate;
    private LoanStatus status;
}
