package com.banking.Bank_Management_System.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Account Entity - Maps to MongoDB "accounts" collection
 */
@Document(collection = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    private String id;

    @Indexed(unique = true)
    private String accountNumber;

    private String accountHolderName;

    private Double balance;

    private String email;

    private String phoneNumber;

    private String accountType;

    private String accountStatus;

    private List<TransactionLog> transactionLogs;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /**
     * Constructor for account creation
     */
    public Account(String accountNumber, String accountHolderName, Double balance,
                   String email, String phoneNumber, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.accountType = accountType;
        this.accountStatus = "ACTIVE";
        this.transactionLogs = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Add transaction log
     */
    public void addTransactionLog(TransactionLog log) {
        if (this.transactionLogs == null) {
            this.transactionLogs = new ArrayList<>();
        }
        this.transactionLogs.add(log);
        this.updatedAt = LocalDateTime.now();
    }



}