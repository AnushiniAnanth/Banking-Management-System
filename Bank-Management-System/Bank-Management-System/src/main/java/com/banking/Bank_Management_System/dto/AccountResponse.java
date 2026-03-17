package com.banking.Bank_Management_System.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for account response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountResponse {

    private String id;

    private String accountNumber;

    private String accountHolderName;

    private String email;

    private String phoneNumber;

    private Double balance;

    private String accountType;

    private String accountStatus;

    private List<TransactionLogResponse> transactionLogs;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}