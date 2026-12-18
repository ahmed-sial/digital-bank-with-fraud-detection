package com.banking.transactionservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransferRequestDto {

    @NotBlank(message = "sender account number is required")
    private String senderAccountNumber;

    @NotBlank(message = "receiver account number is required")
    private String receiverAccountNumber;

    @NotNull(message = "amount is required")
    @Positive(message = "amount should be greater than zero")
    private BigDecimal amount;

    private String description;
}
