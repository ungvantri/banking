package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.SavingsStatus;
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
public class SavingsResponse {
    private Long savingsId;
    private Long customerId;
    private BigDecimal principalAmount;
    private BigDecimal interestRateAnnual;
    private Integer termMonths;
    private CurrencyCode currency;
    private LocalDate maturityDate;
    private BigDecimal accruedInterest;
    private boolean autoRenew;
    private SavingsStatus status;
}
