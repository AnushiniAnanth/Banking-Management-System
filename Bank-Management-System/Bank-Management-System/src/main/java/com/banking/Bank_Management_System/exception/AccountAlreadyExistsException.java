package com.banking.Bank_Management_System.exception;

/**
 * Exception thrown when account already exists
 */
public class AccountAlreadyExistsException extends RuntimeException {

    public AccountAlreadyExistsException(String message) {
        super(message);
    }
}