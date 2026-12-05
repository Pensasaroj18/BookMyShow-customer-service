package com.alpha.customerservice.exception;

public class TicketNotCancellableException extends RuntimeException {
    public TicketNotCancellableException(String message) { super(message); }
}