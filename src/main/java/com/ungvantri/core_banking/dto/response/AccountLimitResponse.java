package com.ungvantri.core_banking.dto.response;

import java.math.BigDecimal;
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
public class AccountLimitResponse {
    private String accountNumber;
    private BigDecimal dailyTransferLimit;
    private BigDecimal perTransactionLimit;
    private BigDecimal usedToday;
}
