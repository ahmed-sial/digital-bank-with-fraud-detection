package com.banking.accountservice.dto;

import com.banking.accountservice.entity.AccountType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateAccountRequestDto {
    @NotBlank(message = "account holder's name is required")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "only alphabetic characters are allowed")
    @JsonProperty("user_name")
    private String accountHolderName;

    @NotBlank(message = "email is required")
    @Email(message = "email format invalid")
    private String email;

    @NotBlank(message = "phone number is required")
    // TODO -> add regex for phone?
    private String phone;

    @NotNull(message = "account type is required")
    @JsonProperty("account_type")
    private AccountType accountType;

    @NotNull(message = "initial deposit is required")
    @PositiveOrZero(message = "initial deposit should be positive or zero")
    @JsonProperty("initial_deposit")
    private BigDecimal initialDeposit;
}
