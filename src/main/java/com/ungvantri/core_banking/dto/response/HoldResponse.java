package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.HoldStatus;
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
public class HoldResponse {
    private Long holdId;
    private String accountNumber;
    private BigDecimal amount;
    private HoldStatus status;
    private String reason;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;
}
