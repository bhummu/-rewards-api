package com.bhumika.rewards.exception;

/**
 * Exception for invalid API request inputs.
 */
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }
}