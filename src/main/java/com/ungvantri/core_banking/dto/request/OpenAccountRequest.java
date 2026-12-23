package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.AccountType;
import com.ungvantri.core_banking.enums.CurrencyCode;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class OpenAccountRequest {

    @NotNull(message = "customerId không được để trống")
    @Positive(message = "customerId phải > 0")
    private Long customerId;

    @NotNull(message = "Loại tài khoản không được để trống")
    private AccountType accountType;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private CurrencyCode currency;
}
