package com.banking.Bank_Management_System.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for creating new account
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAccountRequest {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotBlank(message = "Account holder name is required")
    private String accountHolderName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotNull(message = "Balance is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Balance must be greater than 0")
    private Double balance;

    @NotBlank(message = "Account type is required")
    private String accountType;

    public @NotBlank(message = "Account number is required") String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(@NotBlank(message = "Account number is required") String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public @NotBlank(message = "Account holder name is required") String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(@NotBlank(message = "Account holder name is required") String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public @NotBlank(message = "Email is required") @Email(message = "Email should be valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Email(message = "Email should be valid") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Phone number is required") String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@NotBlank(message = "Phone number is required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public @NotNull(message = "Balance is required") @DecimalMin(value = "0.0", inclusive = false, message = "Balance must be greater than 0") Double getBalance() {
        return balance;
    }

    public void setBalance(@NotNull(message = "Balance is required") @DecimalMin(value = "0.0", inclusive = false, message = "Balance must be greater than 0") Double balance) {
        this.balance = balance;
    }

    public @NotBlank(message = "Account type is required") String getAccountType() {
        return accountType;
    }

    public void setAccountType(@NotBlank(message = "Account type is required") String accountType) {
        this.accountType = accountType;
    }
}
