package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CurrencyCode;
import com.ungvantri.core_banking.enums.TransferChannel;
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
public class ExternalTransferRequest {

    @NotBlank(message = "Số tài khoản nguồn không được để trống")
    @Size(max = 24)
    private String sourceAccountNumber;

    @NotBlank(message = "Mã ngân hàng đích không được để trống")
    @Size(max = 20)
    private String destinationBankCode;

    @NotBlank(message = "Số tài khoản đích không được để trống")
    @Size(max = 34)
    private String destinationAccountNumber;

    @NotBlank(message = "Tên người thụ hưởng không được để trống")
    @Size(max = 120)
    private String beneficiaryName;

    @NotNull(message = "Số tiền không được để trống")
    @DecimalMin(value = "0.01", message = "Số tiền phải > 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal amount;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private CurrencyCode currency;

    private TransferChannel channel;

    @Size(max = 255)
    private String description;
}
