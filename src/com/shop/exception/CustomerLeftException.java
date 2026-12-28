package com.shop.exception;

public class CustomerLeftException extends Exception {

    public final int sold;

    public CustomerLeftException(String message, int sold) {
        super(message);
        this.sold = sold;
    }
}
