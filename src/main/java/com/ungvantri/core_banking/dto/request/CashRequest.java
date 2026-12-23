package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CurrencyCode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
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
public class CashRequest {

    @NotBlank(message = "Số tài khoản không được để trống")
    @Size(max = 24, message = "Số tài khoản tối đa 24 ký tự")
    private String accountNumber;

    @NotNull(message = "Số tiền không được để trống")
    @DecimalMin(value = "0.01", message = "Số tiền phải > 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal amount;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private CurrencyCode currency;

    @Size(max = 255, message = "Mô tả tối đa 255 ký tự")
    private String description;
}
