package com.banking.transactionservice.dto;

import java.math.BigDecimal;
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
public class AmountRequestDto {
    // @NotNull(message = "amount is required")
    // @Positive(message = "amount should be greater than zero")
    private BigDecimal amount;
}
