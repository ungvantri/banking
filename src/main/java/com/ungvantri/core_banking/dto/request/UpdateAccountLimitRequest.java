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
public class UpdateAccountLimitRequest {

    @NotNull(message = "Hạn mức ngày không được để trống")
    @DecimalMin(value = "0.00", message = "Hạn mức ngày phải >= 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal dailyTransferLimit;

    @NotNull(message = "Hạn mức mỗi giao dịch không được để trống")
    @DecimalMin(value = "0.00", message = "Hạn mức mỗi giao dịch phải >= 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal perTransactionLimit;
}
