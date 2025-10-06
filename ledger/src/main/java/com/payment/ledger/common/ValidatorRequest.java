package com.payment.ledger.common;

import com.payment.ledger.dto.AccountBalanceDto;
import com.payment.ledger.exception.ResourceException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;

import java.util.Objects;

@UtilityClass
@Slf4j
public class ValidatorRequest {
    public void validatorCreateRequest(AccountBalanceDto accountBalanceDto) {
        if (Strings.isEmpty(accountBalanceDto.getName())) {
            log.error("Name must be not null");
            throw new ResourceException("Name must be not null");
        }
        if (Strings.isEmpty(accountBalanceDto.getAddress())) {
            log.error("Address must be not null");
            throw new ResourceException("Address must be not null");
        }
        if (Objects.isNull(accountBalanceDto.getBalance())) {
            log.error("Balance must be not null");
            throw new ResourceException("Balance must be not null");
        }
        if (Objects.isNull(accountBalanceDto.getStatus())) {
            log.error("Status must be not null");
            throw new ResourceException("Status must be not null");
        }
    }
}
