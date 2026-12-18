package com.banking.accountservice.mapper;

import com.banking.accountservice.dto.AccountResponseDto;
import com.banking.accountservice.entity.Account;

public class AccountMapper {
    public static AccountResponseDto toDto(Account account) {
        return AccountResponseDto
            .builder()
            .id(account.getId())
            .accountNumber(account.getAccountNumber())
            .accountHolderName(account.getAccountHolderName())
            .email(account.getEmail())
            .phone(account.getPhone())
            .accountType(account.getAccountType())
            .accountStatus(account.getAccountStatus())
            .balance(account.getBalance())
            .dailyTransactionLimit(account.getDailyTransactionLimit())
            .createdAt(account.getCreatedAt())
            .build();
    }
}
