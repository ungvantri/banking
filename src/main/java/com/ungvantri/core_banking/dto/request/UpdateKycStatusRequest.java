package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.KycStatus;
import jakarta.validation.constraints.NotNull;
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
public class UpdateKycStatusRequest {

    @NotNull(message = "Trạng thái KYC không được để trống")
    private KycStatus kycStatus;

    @Size(max = 255, message = "Lý do tối đa 255 ký tự")
    private String reason;
}
