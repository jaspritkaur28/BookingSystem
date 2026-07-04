package com.Project.BookingSystem.exception;

public class NoSlotsAvailableException extends RuntimeException {
    public NoSlotsAvailableException(String message) {
        super(message);
    }

}
