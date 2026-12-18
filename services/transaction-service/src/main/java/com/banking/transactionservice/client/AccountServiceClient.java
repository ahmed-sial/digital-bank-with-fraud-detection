package com.banking.transactionservice.client;

import com.banking.transactionservice.dto.AmountRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service", url = "${account.service.url}")
public interface AccountServiceClient {
    @PutMapping("/api/v1/accounts/{accountNumber}/deduct")
    String deductBalance(
        @PathVariable String accountNumber,
        @RequestBody AmountRequestDto dto
    );
}
