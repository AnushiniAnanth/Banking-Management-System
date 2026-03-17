package com.banking.Bank_Management_System.exception;

/**
 * Exception thrown when account balance is insufficient
 */
public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}