package com.banking.accountservice.service;

import com.banking.accountservice.dto.AccountResponseDto;
import com.banking.accountservice.dto.CreateAccountRequestDto;
import com.banking.accountservice.entity.Account;
import com.banking.accountservice.entity.AccountStatus;
import com.banking.accountservice.entity.AccountType;
import com.banking.accountservice.exceptions.AccountNotFoundException;
import com.banking.accountservice.exceptions.AccountNotInActiveStateException;
import com.banking.accountservice.exceptions.EmailAlreadyExistsException;
import com.banking.accountservice.exceptions.FundsLessThanOrEqualToZeroException;
import com.banking.accountservice.exceptions.InsufficientFundsException;
import com.banking.accountservice.mapper.AccountMapper;
import com.banking.accountservice.repository.AccountRepository;
import java.math.BigDecimal;
import java.security.SecureRandom;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private static final SecureRandom random = new SecureRandom();

    public AccountResponseDto createAccount(CreateAccountRequestDto dto) {
        if (accountRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("email already registered");
        }

        Account account = Account
            .builder()
            .accountNumber(generateAccountNumber())
            .accountHolderName(dto.getAccountHolderName())
            .email(dto.getEmail())
            .phone(dto.getPhone())
            .accountType(dto.getAccountType())
            .accountStatus(AccountStatus.ACTIVE)
            .balance(dto.getInitialDeposit())
            .dailyTransactionLimit(getDailyAccountTransactionLimit(dto.getAccountType()))
            .build();
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.toDto(savedAccount);
    }

    public AccountResponseDto getAccount(String accountNumber) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("account not found"));
        return AccountMapper.toDto(acc);
    }

    public BigDecimal getBalance(String accountNumber) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("account not found"));
        return acc.getBalance();
    }

    public void blockAccount(String accountNumber) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("account not found"));
        acc.setAccountStatus(AccountStatus.BLOCKED);
        accountRepository.save(acc);
    }

    // TODO: daily transaction limit to be incorporated
    public void deductBalance(String accountNumber, BigDecimal balanceToDeduct) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("account not found"));
        if (acc.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotInActiveStateException("account is not in active state");
        }
        if (balanceToDeduct.compareTo(BigDecimal.ZERO) == 0 || balanceToDeduct.compareTo(BigDecimal.ZERO) == -1) {
            throw new FundsLessThanOrEqualToZeroException("funds should be greater than zero");
        } else if (balanceToDeduct.compareTo(acc.getBalance()) == 1) {
            throw new InsufficientFundsException("insufficient funds");
        }
        acc.setBalance(acc.getBalance().subtract(balanceToDeduct));
        accountRepository.save(acc);
    }

    public void creditBalance(String accountNumber, BigDecimal balanceToCredit) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("account not found"));
        if (acc.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotFoundException("account not found");
        }
        acc.setBalance(acc.getBalance().add(balanceToCredit));
        accountRepository.save(acc);
    }

    private BigDecimal getDailyAccountTransactionLimit(AccountType type) {
        if (type == AccountType.SAVINGS)
            return BigDecimal.valueOf(100_000L);
        else
            return BigDecimal.valueOf(500_000L);
    }

    private String generateAccountNumber() {
        String accountNum;
        do {
            long number = random.nextLong(1_000_000_000_000L);
            accountNum = String.format("%012d", number);
        } while(accountRepository.existsByAccountNumber(accountNum));
        return accountNum;
    }
}
