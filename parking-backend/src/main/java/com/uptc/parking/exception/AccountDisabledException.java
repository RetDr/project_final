package com.uptc.parking.exception;

public class AccountDisabledException extends RuntimeException {
    public AccountDisabledException(String message) {
        super(message);
    }

    public AccountDisabledException() {
        super("La cuenta está desactivada.");
    }
}
