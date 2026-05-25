package com.mphasis.eventledgerapi.dto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BalanceResponseDTO {
    private String accountId;
    private BigDecimal balance;
    private String currency;
}
