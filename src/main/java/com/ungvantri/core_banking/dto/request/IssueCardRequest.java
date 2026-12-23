package com.ungvantri.core_banking.dto.request;

import com.ungvantri.core_banking.enums.CardType;
import jakarta.validation.constraints.NotBlank;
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
public class IssueCardRequest {

    @NotBlank(message = "Số tài khoản gắn thẻ không được để trống")
    @Size(max = 24)
    private String accountNumber;

    @NotNull(message = "Loại thẻ không được để trống")
    private CardType cardType;

    @NotBlank(message = "Tên in trên thẻ không được để trống")
    @Size(max = 100, message = "Tên in trên thẻ tối đa 100 ký tự")
    private String holderName;
}
