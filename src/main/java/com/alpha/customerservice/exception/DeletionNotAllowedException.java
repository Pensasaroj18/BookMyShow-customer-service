package com.alpha.customerservice.exception;

public class DeletionNotAllowedException extends RuntimeException {
    public DeletionNotAllowedException(String message) { super(message); }
}