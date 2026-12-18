package com.banking.transactionservice.service;

import com.banking.transactionservice.exceptions.TransactionNotFoundException;
import com.banking.transactionservice.client.AccountServiceClient;
import com.banking.transactionservice.dto.AmountRequestDto;
import com.banking.transactionservice.dto.TransactionResponseDto;
import com.banking.transactionservice.dto.TransferRequestDto;
import com.banking.transactionservice.entity.Transaction;
import com.banking.transactionservice.entity.TransactionStatus;
import com.banking.transactionservice.entity.TransactionType;
import com.banking.transactionservice.event.TransactionInitiatedEvent;
import com.banking.transactionservice.mapper.TransactionMapper;
import com.banking.transactionservice.repository.TransactionRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.TransactionState;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountServiceClient accountServiceClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TRANSACTION_INITIATED_TOPIC = "transaction.initiated";
    private static final String TRANSACTION_COMPLETED_TOPIC = "transaction.completed";
    private static final String TRANSACTION_REFUNDED_TOPIC = "transaction.refunded";

    public TransactionResponseDto transfer(TransferRequestDto dto) {
        accountServiceClient.deductBalance(
           dto.getSenderAccountNumber(),
           AmountRequestDto
           .builder()
           .amount(dto.getAmount())
           .build()
        );
        Transaction transaction = Transaction
            .builder()
            .senderAccountNumber(dto.getSenderAccountNumber())
            .receiverAccountNumber(dto.getReceiverAccountNumber())
            .amount(dto.getAmount())
            .transactionType(TransactionType.TRANSFER)
            .transactionStatus(TransactionStatus.PROCESSING)
            .description(dto.getDescription())
            .reasonToFailure(null)
            .referenceNumber(UUID.randomUUID().toString())
            .completedAt(null)
            .build();
        Transaction savedTransaction = transactionRepository.save(transaction);
        TransactionInitiatedEvent event = TransactionInitiatedEvent
            .builder()
            .transactionId(savedTransaction.getId())
            .senderAccountNumber(savedTransaction.getSenderAccountNumber())
            .receiverAccountNumber(savedTransaction.getReceiverAccountNumber())
            .amount(savedTransaction.getAmount())
            .description(savedTransaction.getDescription())
            .build();
        kafkaTemplate.send(TRANSACTION_INITIATED_TOPIC, savedTransaction.getId(), event);
        return TransactionMapper.toDto(savedTransaction);
    }

    public TransactionResponseDto getTransaction(String transactionId) {
        Transaction t = transactionRepository.findById(transactionId)
            .orElseThrow(() -> new TransactionNotFoundException("transaction not found"));
        return TransactionMapper.toDto(t);
    }

    public List<TransactionResponseDto> getTransactionHistory(String accountNumber) {
        return transactionRepository
            .findBySenderAccountNumberOrderByCreatedAtDesc(accountNumber)
            .stream()
            .map(TransactionMapper::toDto)
            .collect(Collectors.toList());
    }

}
