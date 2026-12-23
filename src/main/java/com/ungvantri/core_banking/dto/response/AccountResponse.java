package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.AccountStatus;
import com.ungvantri.core_banking.enums.AccountType;
import com.ungvantri.core_banking.enums.CurrencyCode;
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
public class AccountResponse {
    private String accountNumber;
    private Long customerId;
    private AccountType accountType;
    private CurrencyCode currency;
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private BigDecimal holdAmount;
    private AccountStatus status;
    private LocalDateTime openedAt;
}
