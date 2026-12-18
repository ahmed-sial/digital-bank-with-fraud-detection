package com.banking.transactionservice.mapper;

import com.banking.transactionservice.dto.TransactionResponseDto;
import com.banking.transactionservice.entity.Transaction;

public class TransactionMapper {
    public static TransactionResponseDto toDto(Transaction t) {
        return TransactionResponseDto
            .builder()
            .id(t.getId())
            .senderAccountNumber(t.getSenderAccountNumber())
            .receiverAccountNumber(t.getReceiverAccountNumber())
            .amount(t.getAmount())
            .transactionType(t.getTransactionType())
            .transactionStatus(t.getTransactionStatus())
            .description(t.getDescription())
            .reasonToFailure(t.getReasonToFailure())
            .referenceNumber(t.getReferenceNumber())
            .createdAt(t.getCreatedAt())
            .completedAt(t.getCompletedAt())
            .build();
    }
}
