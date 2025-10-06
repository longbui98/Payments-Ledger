package com.payment.ledger.service;

import com.payment.ledger.dto.AccountBalanceDto;
import com.payment.ledger.dto.TransferFundsRequestDto;

public interface IAccountBalanceService {
    AccountBalanceDto createNewAccount(AccountBalanceDto account);
    AccountBalanceDto getAccountBalanceDetails(Integer id);
    void transferFunds(TransferFundsRequestDto transferFundsRequestDto);
}
