package com.banking.accountservice.controller;

import com.banking.accountservice.dto.AccountResponseDto;
import com.banking.accountservice.dto.AmountRequestDto;
import com.banking.accountservice.dto.CreateAccountRequestDto;
import com.banking.accountservice.service.AccountService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount(
        @Valid @RequestBody CreateAccountRequestDto dto
    ) {
        log.info("Creating account for email: {}", dto.getEmail());
        AccountResponseDto response = accountService.createAccount(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDto> getAccount(
        @PathVariable String accountNumber
    ) {
        log.info("Fetching account: {}", accountNumber);
        return ResponseEntity.ok(accountService.getAccount(accountNumber));
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<BigDecimal> getBalance(
        @PathVariable String accountNumber
    ) {
        log.info("Fetching balance for account: {}", accountNumber);
        return ResponseEntity.ok(accountService.getBalance(accountNumber));
    }

    @PutMapping("/{accountNumber}/block")
    public ResponseEntity<Void> blockAccount(
        @PathVariable String accountNumber
    ) {
        log.info("Blocking account: {}", accountNumber);
        accountService.blockAccount(accountNumber);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{accountNumber}/deduct")
    public ResponseEntity<Void> deductBalance(
        @PathVariable String accountNumber,
        @Valid @RequestBody AmountRequestDto dto
    ) {
        log.info("Deducting {} from account: {}", dto.getAmount(), accountNumber);
        accountService.deductBalance(accountNumber, dto.getAmount());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{accountNumber}/credit")
    public ResponseEntity<Void> creditBalance(
        @PathVariable String accountNumber,
        @Valid @RequestBody AmountRequestDto dto
    ) {
        log.info("Crediting {} to account: {}", dto.getAmount(), accountNumber);
        accountService.creditBalance(accountNumber, dto.getAmount());
        return ResponseEntity.ok().build();
    }
}
