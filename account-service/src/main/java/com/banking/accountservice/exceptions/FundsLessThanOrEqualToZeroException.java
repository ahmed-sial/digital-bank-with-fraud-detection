package com.banking.accountservice.exceptions;

public class FundsLessThanOrEqualToZeroException extends RuntimeException {
    public FundsLessThanOrEqualToZeroException(String msg) {
        super(msg);
    }
}
