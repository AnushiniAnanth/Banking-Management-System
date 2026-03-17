package com.banking.Bank_Management_System.controller;

import com.banking.Bank_Management_System.dto.AccountResponse;
import com.banking.Bank_Management_System.dto.CreateAccountRequest;
import com.banking.Bank_Management_System.dto.TransactionLogRequest;
import com.banking.Bank_Management_System.dto.TransactionLogResponse;
import com.banking.Bank_Management_System.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Account operations
 */
@RestController
@RequestMapping("/accounts")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AccountController {

    @Autowired
    private AccountService accountService;

    /**
     * Create a new account
     * POST /api/accounts/create
     */
    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        AccountResponse response = accountService.createAccount(request);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Account created successfully");
        result.put("data", response);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    /**
     * Get account details
     * GET /api/accounts/{accountNumber}
     */
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccountDetails(@PathVariable String accountNumber) {
        AccountResponse response = accountService.getAccountDetails(accountNumber);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Account details retrieved successfully");
        result.put("data", response);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Check account balance
     * GET /api/accounts/{accountNumber}/balance
     */
    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<?> getAccountBalance(@PathVariable String accountNumber) {
        Double balance = accountService.getAccountBalance(accountNumber);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Account balance retrieved successfully");
        result.put("accountNumber", accountNumber);
        result.put("balance", balance);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Withdraw amount
     * POST /api/accounts/{accountNumber}/withdraw
     */
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<?> withdrawAmount(
            @PathVariable String accountNumber,
            @Valid @RequestBody TransactionLogRequest request) {
        request.setType("WITHDRAWAL");
        AccountResponse response = accountService.withdrawAmount(accountNumber, request);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Withdrawal successful");
        result.put("data", response);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Deposit amount
     * POST /api/accounts/{accountNumber}/deposit
     */
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<?> depositAmount(
            @PathVariable String accountNumber,
            @Valid @RequestBody TransactionLogRequest request) {
        request.setType("DEPOSIT");
        AccountResponse response = accountService.depositAmount(accountNumber, request);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Deposit successful");
        result.put("data", response);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Get transaction history
     * GET /api/accounts/{accountNumber}/transactions
     */
    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<?> getTransactionHistory(@PathVariable String accountNumber) {
        List<TransactionLogResponse> transactions = accountService.getTransactionHistory(accountNumber);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Transaction history retrieved successfully");
        result.put("accountNumber", accountNumber);
        result.put("count", transactions.size());
        result.put("transactions", transactions);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Get all accounts
     * GET /api/accounts
     */
    @GetMapping
    public ResponseEntity<?> getAllAccounts() {
        List<AccountResponse> accounts = accountService.getAllAccounts();
        Map<String, Object> result = new HashMap<>();
        result.put("message", "All accounts retrieved successfully");
        result.put("count", accounts.size());
        result.put("data", accounts);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Get all active accounts
     * GET /api/accounts/status/active
     */
    @GetMapping("/status/active")
    public ResponseEntity<?> getAllActiveAccounts() {
        List<AccountResponse> accounts = accountService.getAllActiveAccounts();
        Map<String, Object> result = new HashMap<>();
        result.put("message", "All active accounts retrieved successfully");
        result.put("count", accounts.size());
        result.put("data", accounts);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /**
     * Delete account
     * DELETE /api/accounts/{accountNumber}
     */
    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<?> deleteAccount(@PathVariable String accountNumber) {
        accountService.deleteAccount(accountNumber);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Account closed successfully");
        result.put("accountNumber", accountNumber);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}