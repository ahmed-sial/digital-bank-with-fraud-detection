package com.banking.accountservice.service;

import java.math.BigDecimal;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

/*
 * This class will consume transaction completed event and fraud detection event.
 */


@RequiredArgsConstructor
@Service
@Slf4j
public class AccountEventConsumer {

    private final AccountService accountService;

    @KafkaListener(topics = "transaction.completed")
    public void consumeTransactionCompletedEvent(
        @Payload Map<String, Object> payload
    ) {
        try {
            String receiverAccountNumber = (String)payload.get("receiverAccountNumber");
            BigDecimal amount = new BigDecimal(payload.get("amount").toString());
            accountService.creditBalance(receiverAccountNumber, amount);
        } catch(Exception e) {
            log.error("error crediting money to account {}", e.getMessage());
        }
    }

    @KafkaListener(topics = "fraud.detected")
    public void consumeFraudDetectedEvent(
        @Payload Map<String, Object> payload
    ) {
        try {
            String senderAccountNumber = (String)payload.get("senderAccountNumber");
            accountService.blockAccount(senderAccountNumber);
        } catch(Exception e) {
            log.error("error crediting money to account {}", e.getMessage());
        }
    }
}
