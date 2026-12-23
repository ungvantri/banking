package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CurrencyCode;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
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
public class CreateLoanRequest {

    @NotNull(message = "customerId không được để trống")
    @Positive(message = "customerId phải > 0")
    private Long customerId;

    @NotBlank(message = "Tài khoản giải ngân không được để trống")
    @Size(max = 24)
    private String disbursementAccountNumber;

    @NotNull(message = "Số tiền vay không được để trống")
    @DecimalMin(value = "1000000.00", message = "Số tiền vay tối thiểu 1,000,000")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal principalAmount;

    @NotNull(message = "Kỳ hạn vay không được để trống")
    @Min(value = 1, message = "Kỳ hạn tối thiểu 1 tháng")
    @Max(value = 360, message = "Kỳ hạn tối đa 360 tháng")
    private Integer termMonths;

    @NotNull(message = "Lãi suất năm không được để trống")
    @DecimalMin(value = "0.01", message = "Lãi suất phải > 0")
    @DecimalMax(value = "100.00", message = "Lãi suất tối đa 100%")
    @Digits(integer = 3, fraction = 2)
    private BigDecimal annualInterestRate;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private CurrencyCode currency;
}
