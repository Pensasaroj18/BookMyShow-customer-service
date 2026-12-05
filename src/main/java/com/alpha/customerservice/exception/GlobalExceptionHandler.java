package com.alpha.customerservice.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import com.alpha.customerservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ResponseStructure<String>> build(HttpStatus status, String message, String data) {
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(status.value());
        rs.setMessage(message);
        rs.setData(data);
        return new ResponseEntity<>(rs, status);
    }

    // ---------- customer ----------
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleCustomerNotFound() {
        return build(HttpStatus.NOT_FOUND, "Customer Not Found", "Customer Not Found");
    }

    @ExceptionHandler(CustomerAlreadyExistWithContactException.class)
    public ResponseEntity<ResponseStructure<String>> handleCustomerAlreadyExist() {
        return build(HttpStatus.CONFLICT, "Customer Already Exists", "Customer is already present with this mobile no");
    }

    @ExceptionHandler(DeletionNotAllowedException.class)
    public ResponseEntity<ResponseStructure<String>> handleDeletionNotAllowed(DeletionNotAllowedException e) {
        return build(HttpStatus.CONFLICT, "Deletion Not Allowed", e.getMessage());
    }

    // ---------- ticket and refund ----------
    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleTicketNotFound() {
        return build(HttpStatus.NOT_FOUND, "Ticket Not Found", "Ticket not found");
    }

    @ExceptionHandler(TicketNotCancellableException.class)
    public ResponseEntity<ResponseStructure<String>> handleNotCancellable(TicketNotCancellableException e) {
        return build(HttpStatus.CONFLICT, "Ticket Cannot Be Cancelled", e.getMessage());
    }

    @ExceptionHandler(RefundNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleRefundNotFound(RefundNotFoundException e) {
        return build(HttpStatus.NOT_FOUND, "Refund Not Found", e.getMessage());
    }

    // ---------- errors coming from theater service ----------
    @ExceptionHandler(SeatBookingFailedException.class)
    public ResponseEntity<ResponseStructure<String>> handleSeatBookingFailed(SeatBookingFailedException e) {
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(e.getStatus().value());
        rs.setMessage("Seat Booking Failed");
        rs.setData(e.getMessage());
        return new ResponseEntity<>(rs, e.getStatus());
    }

    // theater service is stopped or the network failed
    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterDown() {
        return build(HttpStatus.SERVICE_UNAVAILABLE, "Theater Service Unavailable",
                "Theater service is not reachable. Please try again later");
    }

    // theater service crashed (its own 500)
    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterError() {
        return build(HttpStatus.BAD_GATEWAY, "Theater Service Error",
                "Theater service failed to process the request");
    }

    // ---------- validation (now returns HTTP 400) ----------
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Map<String, String>>> handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> map = new HashMap<>();
        for (ObjectError error : ex.getAllErrors()) {
            String field = (error instanceof FieldError fe) ? fe.getField() : error.getObjectName();
            map.put(field, error.getDefaultMessage());
        }

        ResponseStructure<Map<String, String>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
        rs.setMessage("Data Validation Failed, ERROR COUNT: " + ex.getErrorCount());
        rs.setData(map);

        return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ResponseStructure<Map<String, String>>> handleParamValidation(HandlerMethodValidationException ex) {

        Map<String, String> map = new HashMap<>();
        ex.getParameterValidationResults().forEach(result ->
                result.getResolvableErrors().forEach(error ->
                        map.put(result.getMethodParameter().getParameterName(), error.getDefaultMessage())));

        ResponseStructure<Map<String, String>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
        rs.setMessage("Request Validation Failed");
        rs.setData(map);

        return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterClientError(HttpClientErrorException e) {
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(e.getStatusCode().value());
        rs.setMessage("Request Failed");
        rs.setData(e.getResponseBodyAsString());
        return new ResponseEntity<>(rs, e.getStatusCode());
    }
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ResponseStructure<String>> handleInvalidCredentials(InvalidCredentialsException e) {
        return build(HttpStatus.UNAUTHORIZED, "Login Failed", e.getMessage());
    }
}