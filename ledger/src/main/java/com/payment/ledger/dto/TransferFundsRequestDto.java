package com.payment.ledger.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TransferFundsRequestDto {
    private int fromAccountId;
    private BigDecimal amount;
    private int toAccountId;
}
