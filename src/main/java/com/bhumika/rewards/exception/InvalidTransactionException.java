package com.bhumika.rewards.exception;

/**
 * Exception for invalid transaction data.
 */
public class InvalidTransactionException extends RuntimeException {

    public InvalidTransactionException(String message) {
        super(message);
    }
}
