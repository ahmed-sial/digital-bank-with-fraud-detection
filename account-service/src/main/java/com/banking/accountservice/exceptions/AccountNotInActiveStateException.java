package com.banking.accountservice.exceptions;

public class AccountNotInActiveStateException extends RuntimeException {
    public AccountNotInActiveStateException(String msg) {
        super(msg);
    }
}
