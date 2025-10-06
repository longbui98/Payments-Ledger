package com.payment.ledger.controller;

import com.payment.ledger.common.HttpPath;
import com.payment.ledger.dto.AccountBalanceDto;
import com.payment.ledger.dto.TransferFundsRequestDto;
import com.payment.ledger.service.IAccountBalanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(HttpPath.PAYMENT_LEDGES)
public class AccountBalanceController {
    private final IAccountBalanceService accountBalanceService;

    public AccountBalanceController(IAccountBalanceService accountBalanceService) {
        this.accountBalanceService = accountBalanceService;
    }

    @PostMapping("/accounts")
    public ResponseEntity<AccountBalanceDto> createNewAccount(@RequestBody AccountBalanceDto accountBalanceDto) {
        AccountBalanceDto response = accountBalanceService.createNewAccount(accountBalanceDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<AccountBalanceDto> getAccountBalanceDetails(@PathVariable("accountId") int accountId) {
        AccountBalanceDto response = accountBalanceService.getAccountBalanceDetails(accountId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/transactions")
    public ResponseEntity<?> transferFunds(@RequestBody TransferFundsRequestDto transferFundsRequestDto) {
        accountBalanceService.transferFunds(transferFundsRequestDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
