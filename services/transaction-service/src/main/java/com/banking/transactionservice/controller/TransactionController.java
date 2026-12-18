package com.banking.transactionservice.controller;

import com.banking.transactionservice.dto.TransactionResponseDto;
import com.banking.transactionservice.dto.TransferRequestDto;
import com.banking.transactionservice.exceptions.TransactionNotFoundException;
import com.banking.transactionservice.service.TransactionService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDto> transfer(
        @Valid @RequestBody TransferRequestDto dto
    ) {
        return ResponseEntity.accepted().body(transactionService.transfer(dto));
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransaction(
        @PathVariable String transactionId
    ) {
        return ResponseEntity.ok(transactionService.getTransaction(transactionId));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDto>> getTransactionHistory(
        @RequestParam String accountNumber
    ) {
        return ResponseEntity.ok(transactionService.getTransactionHistory(accountNumber));
    }

    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<Void> handleTransactionNotFound(
        TransactionNotFoundException exception
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
