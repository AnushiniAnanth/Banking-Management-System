package com.banking.Bank_Management_System.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * TransactionLog - Embedded document within Account
 * Stores duplicate/cache of transactions
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionLog {

    private String transactionId;

    private String type; // DEPOSIT or WITHDRAWAL

    private Double amount;

    private LocalDate date;

    private String status; // SUCCESS, PENDING, FAILED

    private String description;



}