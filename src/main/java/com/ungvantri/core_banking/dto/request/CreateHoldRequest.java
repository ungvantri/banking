package com.ungvantri.core_banking.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class CreateHoldRequest {

    @NotNull(message = "Số tiền tạm giữ không được để trống")
    @DecimalMin(value = "0.01", message = "Số tiền tạm giữ phải > 0")
    @Digits(integer = 15, fraction = 4)
    private BigDecimal amount;

    @NotBlank(message = "Lý do tạm giữ không được để trống")
    @Size(max = 255, message = "Lý do tối đa 255 ký tự")
    private String reason;

    @Future(message = "Thời điểm hết hạn phải ở tương lai")
    private LocalDateTime expiresAt;
}
