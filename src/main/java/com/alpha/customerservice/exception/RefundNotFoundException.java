package com.alpha.customerservice.exception;

public class RefundNotFoundException extends RuntimeException {
    public RefundNotFoundException() { super("Refund not found for this ticket"); }
}