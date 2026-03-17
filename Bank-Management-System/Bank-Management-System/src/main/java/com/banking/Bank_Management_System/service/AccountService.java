package com.banking.Bank_Management_System.service;

import com.banking.Bank_Management_System.dto.AccountResponse;
import com.banking.Bank_Management_System.dto.CreateAccountRequest;
import com.banking.Bank_Management_System.dto.TransactionLogRequest;
import com.banking.Bank_Management_System.dto.TransactionLogResponse;
import com.banking.Bank_Management_System.entity.Account;
import com.banking.Bank_Management_System.entity.TransactionLog;
import com.banking.Bank_Management_System.exception.AccountAlreadyExistsException;
import com.banking.Bank_Management_System.exception.AccountNotFoundException;
import com.banking.Bank_Management_System.exception.InsufficientBalanceException;
import com.banking.Bank_Management_System.exception.InvalidAmountException;
import com.banking.Bank_Management_System.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service layer for Account operations
 */
@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Create a new account
     */
    public AccountResponse createAccount(CreateAccountRequest request) {
        // Validate: Account number must be unique
        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new AccountAlreadyExistsException(
                    "Account number " + request.getAccountNumber() + " already exists"
            );
        }

        // Validate: Balance must be positive
        if (request.getBalance() <= 0) {
            throw new InvalidAmountException("Balance must be positive");
        }

        // Create new account
        Account account = new Account(
                request.getAccountNumber(),
                request.getAccountHolderName(),
                request.getBalance(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getAccountType()
        );

        // Record initial deposit
        TransactionLog initialTransaction = new TransactionLog();
        initialTransaction.setTransactionId(UUID.randomUUID().toString());
        initialTransaction.setType("DEPOSIT");
        initialTransaction.setAmount(request.getBalance());
        initialTransaction.setDate(LocalDate.now());
        initialTransaction.setStatus("SUCCESS");
        initialTransaction.setDescription("Initial account creation deposit");
        account.addTransactionLog(initialTransaction);

        // Save to MongoDB
        Account savedAccount = accountRepository.save(account);
        return convertToResponse(savedAccount);
    }

    /**
     * Get account details
     */
    public AccountResponse getAccountDetails(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));
        return convertToResponse(account);
    }

    /**
     * Get account balance
     */
    public Double getAccountBalance(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));
        return account.getBalance();
    }

    /**
     * Withdraw amount from account
     */
    public AccountResponse withdrawAmount(String accountNumber, TransactionLogRequest request) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));

        // Validate amount
        if (request.getAmount() <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        // Validate balance - IMPORTANT: Withdraw should not exceed balance
        if (request.getAmount() > account.getBalance()) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Current: " + account.getBalance() +
                            ", Requested: " + request.getAmount()
            );
        }

        // Deduct amount
        account.setBalance(account.getBalance() - request.getAmount());

        // Record transaction
        TransactionLog transactionLog = new TransactionLog();
        transactionLog.setTransactionId(UUID.randomUUID().toString());
        transactionLog.setType("WITHDRAWAL");
        transactionLog.setAmount(request.getAmount());
        transactionLog.setDate(LocalDate.now());
        transactionLog.setStatus("SUCCESS");
        transactionLog.setDescription("Withdrawal transaction");
        account.addTransactionLog(transactionLog);

        // Save to MongoDB
        Account updatedAccount = accountRepository.save(account);
        return convertToResponse(updatedAccount);
    }

    /**
     * Deposit amount to account
     */
    public AccountResponse depositAmount(String accountNumber, TransactionLogRequest request) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));

        // Validate amount
        if (request.getAmount() <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        // Add amount
        account.setBalance(account.getBalance() + request.getAmount());

        // Record transaction
        TransactionLog transactionLog = new TransactionLog();
        transactionLog.setTransactionId(UUID.randomUUID().toString());
        transactionLog.setType("DEPOSIT");
        transactionLog.setAmount(request.getAmount());
        transactionLog.setDate(LocalDate.now());
        transactionLog.setStatus("SUCCESS");
        transactionLog.setDescription("Deposit transaction");
        account.addTransactionLog(transactionLog);

        // Save to MongoDB
        Account updatedAccount = accountRepository.save(account);
        return convertToResponse(updatedAccount);
    }

    /**
     * Get all accounts
     */
    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get all active accounts
     */
    public List<AccountResponse> getAllActiveAccounts() {
        return accountRepository.findByAccountStatus("ACTIVE")
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get transaction history
     */
    public List<TransactionLogResponse> getTransactionHistory(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));

        if (account.getTransactionLogs() == null || account.getTransactionLogs().isEmpty()) {
            return new java.util.ArrayList<>();
        }

        return account.getTransactionLogs()
                .stream()
                .map(this::convertTransactionToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Delete account (soft delete)
     */
    public void deleteAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with number " + accountNumber + " not found"
                ));

        account.setAccountStatus("CLOSED");
        account.setUpdatedAt(LocalDateTime.now());
        accountRepository.save(account);
    }

    /**
     * Helper: Convert Account to AccountResponse
     */
    private AccountResponse convertToResponse(Account account) {
        List<TransactionLogResponse> transactionResponses = account.getTransactionLogs() != null ?
                account.getTransactionLogs().stream()
                        .map(this::convertTransactionToResponse)
                        .collect(Collectors.toList()) :
                new java.util.ArrayList<>();

        return AccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountHolderName(account.getAccountHolderName())
                .email(account.getEmail())
                .phoneNumber(account.getPhoneNumber())
                .balance(account.getBalance())
                .accountType(account.getAccountType())
                .accountStatus(account.getAccountStatus())
                .transactionLogs(transactionResponses)
                .createdAt(account.getCreatedAt())
                .updatedAt(account.getUpdatedAt())
                .build();
    }

    /**
     * Helper: Convert TransactionLog to TransactionLogResponse
     */
    private TransactionLogResponse convertTransactionToResponse(TransactionLog log) {
        return TransactionLogResponse.builder()
                .transactionId(log.getTransactionId())
                .type(log.getType())
                .amount(log.getAmount())
                .date(log.getDate())
                .status(log.getStatus())
                .description(log.getDescription())
                .build();
    }
}