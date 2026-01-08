package com.thorat.workshop.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;

@RestControllerAdvice
public class CustomerExceptionAdvice {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ProblemDetail handleCustomerNotFoundException(final CustomerNotFoundException exception,
                                                         HttpServletRequest request){
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
                problemDetail.setTitle("Customer not found.");
                problemDetail.setDetail(exception.getMessage());
                problemDetail.setInstance(URI.create(request.getRequestURI()));
                problemDetail.setProperty("timestamp", Instant.now());
    return problemDetail;
    }
}
