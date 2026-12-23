package com.ungvantri.core_banking.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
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
public class UpdateCardLimitRequest {

    @NotNull(message = "Hạn mức POS ngày không được để trống")
    @DecimalMin(value = "0.00", message = "Hạn mức POS phải >= 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal dailyPosLimit;

    @NotNull(message = "Hạn mức ATM ngày không được để trống")
    @DecimalMin(value = "0.00", message = "Hạn mức ATM phải >= 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal dailyAtmLimit;

    @NotNull(message = "Cờ thanh toán online không được để trống")
    private Boolean onlinePaymentEnabled;
}
