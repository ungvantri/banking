package com.ungvantri.core_banking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class ReverseTransactionRequest {

    @NotBlank(message = "Lý do đảo giao dịch không được để trống")
    @Size(max = 255, message = "Lý do tối đa 255 ký tự")
    private String reason;
}
