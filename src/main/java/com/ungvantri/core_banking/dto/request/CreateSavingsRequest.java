package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CurrencyCode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateSavingsRequest {

    @NotBlank(message = "Số tài khoản nguồn không được để trống")
    @Size(max = 24)
    private String fundingAccountNumber;

    @NotNull(message = "Số tiền gửi không được để trống")
    @DecimalMin(value = "100000.00", message = "Số tiền gửi tối thiểu 100,000")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal principalAmount;

    @NotNull(message = "Kỳ hạn gửi không được để trống")
    @Min(value = 1, message = "Kỳ hạn tối thiểu 1 tháng")
    @Max(value = 60, message = "Kỳ hạn tối đa 60 tháng")
    private Integer termMonths;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private CurrencyCode currency;

    @Builder.Default
    private Boolean autoRenew = Boolean.FALSE;
}
