package com.retailer.ConsumerRewards.Exception;

/**
 * Exception thrown when transaction data is invalid.
 */
public class InvalidTransactionException extends RuntimeException {

    public InvalidTransactionException(String message) {
        super(message);
    }
}