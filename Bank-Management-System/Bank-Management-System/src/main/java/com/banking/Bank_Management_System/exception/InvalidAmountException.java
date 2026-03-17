package com.banking.Bank_Management_System.exception;

/**
 * Exception thrown when amount is invalid
 */
public class InvalidAmountException extends RuntimeException {

    public InvalidAmountException(String message) {
        super(message);
    }
}