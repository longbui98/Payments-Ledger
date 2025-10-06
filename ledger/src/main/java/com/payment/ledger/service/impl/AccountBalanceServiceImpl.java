package com.payment.ledger.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.payment.ledger.common.ValidatorRequest;
import com.payment.ledger.dto.AccountBalanceDto;
import com.payment.ledger.dto.TransferFundsRequestDto;
import com.payment.ledger.entity.AccountBalance;
import com.payment.ledger.exception.ResourceException;
import com.payment.ledger.repository.IAccountBalanceRepository;
import com.payment.ledger.service.IAccountBalanceService;
import com.payment.ledger.service.ICacheService;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
public class AccountBalanceServiceImpl implements IAccountBalanceService {
    private final ICacheService cacheService;
    private final IAccountBalanceRepository accountBalanceRepository;

    public AccountBalanceServiceImpl(ICacheService cacheService, IAccountBalanceRepository accountBalanceRepository) {
        this.cacheService = cacheService;
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Override
    public AccountBalanceDto createNewAccount(AccountBalanceDto account) {
        ValidatorRequest.validatorCreateRequest(account);
        AccountBalance accountToBeSaved = AccountBalance.builder()
                .id(account.getId())
                .name(account.getName())
                .address(account.getAddress())
                .balance(account.getBalance())
                .status(account.getStatus())
                .createdTime((int) Instant.now().getEpochSecond())
                .updatedTime((int) Instant.now().getEpochSecond())
                .build();
        AccountBalance accountBalance = accountBalanceRepository.save(accountToBeSaved);
        cacheService.set(String.valueOf(accountBalance.getId()), accountBalance);
        return AccountBalanceDto.toAccountBalanceDto(accountBalance);
    }

    @Override
    public AccountBalanceDto getAccountBalanceDetails(Integer id) {
        Optional<Objects> currentAccountBalance = cacheService.get(String.valueOf(id));
        if (currentAccountBalance.isPresent()) {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.convertValue(currentAccountBalance.get(), AccountBalanceDto.class);
        }
        Optional<AccountBalance> response = accountBalanceRepository.findById(id);
        if (response.isEmpty()) {
            log.error("Error while getting with account id: {}", id);
            throw new ResourceException(String.format("Account id %d not found", id));
        }

        AccountBalance accountBalance = response.get();
        cacheService.set(String.valueOf(id), accountBalance);
        return AccountBalanceDto.toAccountBalanceDto(accountBalance);
    }

    @Override
    @Transactional
    public void transferFunds(TransferFundsRequestDto transferFundsRequestDto) {
        Optional<AccountBalance> currentFromAccountDetailsOptional = accountBalanceRepository.findById(transferFundsRequestDto.getFromAccountId());
        if (currentFromAccountDetailsOptional.isEmpty()) {
            log.error("From account does not exits with id{}", transferFundsRequestDto.getFromAccountId());
            throw new ResourceException(String.format("From Account id %d not found", transferFundsRequestDto.getFromAccountId()));
        }

        Optional<AccountBalance> currentToAccountDetailsOptional = accountBalanceRepository.findById(transferFundsRequestDto.getToAccountId());
        if (currentToAccountDetailsOptional.isEmpty()) {
            log.error("To account does not exits with id{}", transferFundsRequestDto.getFromAccountId());
            throw new ResourceException(String.format("To Account id %d not found", transferFundsRequestDto.getFromAccountId()));
        }

        AccountBalance currentFromAccountDetails = currentFromAccountDetailsOptional.get();
        if (currentFromAccountDetails.getBalance().subtract(transferFundsRequestDto.getAmount()).compareTo(BigDecimal.ZERO) < 0 ) {
            log.error("From account id{} does not enough balance {}", transferFundsRequestDto.getFromAccountId(), transferFundsRequestDto.getAmount());
            throw new ResourceException(String.format("From account id %d does not enough balance %s",
                    transferFundsRequestDto.getFromAccountId(), transferFundsRequestDto.getAmount()));
        }

        BigDecimal newBalanceFromAccount = currentFromAccountDetails.getBalance().subtract(transferFundsRequestDto.getAmount());
        currentFromAccountDetails.setBalance(newBalanceFromAccount);
        accountBalanceRepository.save(currentFromAccountDetails);

        AccountBalance currentToAccountDetails = currentToAccountDetailsOptional.get();
        BigDecimal newBalanceToAccount = currentToAccountDetails.getBalance().add(transferFundsRequestDto.getAmount());
        currentToAccountDetails.setBalance(newBalanceToAccount);
        accountBalanceRepository.save(currentToAccountDetails);
    }
}
