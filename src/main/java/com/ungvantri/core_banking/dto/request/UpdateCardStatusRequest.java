package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CardStatus;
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
public class UpdateCardStatusRequest {

    @NotNull(message = "Trạng thái thẻ không được để trống")
    private CardStatus status;

    @Size(max = 255)
    private String reason;
}
