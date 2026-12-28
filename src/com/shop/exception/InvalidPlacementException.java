package com.shop.exception;

/**
 * Thrown when an item cannot be placed or removed due to puzzle rules.
 */
public class InvalidPlacementException extends Exception {
    // Creates a checked exception with the reason for an invalid placement or removal.
    public InvalidPlacementException(String message){
        super(message);
    }
}
