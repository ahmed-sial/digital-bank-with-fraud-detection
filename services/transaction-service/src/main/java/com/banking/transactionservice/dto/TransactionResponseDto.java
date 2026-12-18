package com.banking.transactionservice.dto;

import com.banking.transactionservice.entity.TransactionStatus;
import java.math.BigDecimal;
import com.banking.transactionservice.entity.TransactionType;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TransactionResponseDto {
    private String id;
    private String senderAccountNumber;
    private String receiverAccountNumber;
    private BigDecimal amount;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private String description;
    private String reasonToFailure;
    private String referenceNumber;
    private Instant createdAt;
    private Instant completedAt;
}
