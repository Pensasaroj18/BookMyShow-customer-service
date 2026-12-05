package com.alpha.customerservice.exception;

import org.springframework.http.HttpStatusCode;

public class SeatBookingFailedException extends RuntimeException {

    private final HttpStatusCode status;

    public SeatBookingFailedException(String message, HttpStatusCode status) {
        super(message);
        this.status = status;
    }

    public HttpStatusCode getStatus() { return status; }
}