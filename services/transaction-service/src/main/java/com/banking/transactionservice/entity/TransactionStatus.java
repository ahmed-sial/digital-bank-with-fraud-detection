package com.banking.transactionservice.entity;

/*
 * Clean transaction => PENDING -> PROCESSING -> COMPLETED
 * Suspicious detected => PENDING -> PROCESSING -> PENDING_VERIFICATION
 * Suspicious detected (verified by sender) => PENDING -> PROCESSING -> PENDING_VERIFICATION -> COMPLETED
 * Suspicious detected (not verified by sender) => PENDING -> PROCESSING -> PENDING_VERIFICATION -> FLAGGED (refund back to sender)
 * Failed transaction => PENDING -> PROCESSING -> FAILED
 */
public enum TransactionStatus {
    PENDING,
    PROCESSING,
    COMPLETED,
    PENDING_VERIFICATION,
    FLAGGED,
    FAILED
}
