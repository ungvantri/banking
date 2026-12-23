package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.CardStatus;
import com.ungvantri.core_banking.enums.CardType;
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
public class CardResponse {
    private Long cardId;
    private String accountNumber;
    private String maskedPan;
    private CardType cardType;
    private String holderName;
    private String expiryDate;
    private CardStatus status;
    private BigDecimal dailyPosLimit;
    private BigDecimal dailyAtmLimit;
    private boolean onlinePaymentEnabled;
}
