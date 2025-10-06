package com.payment.ledger.dto;

import com.payment.ledger.entity.AccountBalance;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountBalanceDto {
    private Integer id;
    private String name;
    private String address;
    private BigDecimal balance;
    private Boolean status;
    private Integer createdTime;
    private Integer updatedTime;

    public static AccountBalanceDto toAccountBalanceDto(AccountBalance accountBalance){
        return AccountBalanceDto.builder()
                .id(accountBalance.getId())
                .name(accountBalance.getName())
                .address(accountBalance.getAddress())
                .balance(accountBalance.getBalance())
                .status(accountBalance.getStatus())
                .createdTime(accountBalance.getCreatedTime())
                .updatedTime(accountBalance.getUpdatedTime())
                .build();
    }
}
