package com.betterme.backend.exception;

import org.springframework.http.HttpStatus;

import com.betterme.backend.enumeration.ErrorType;

public abstract class BetterMeException extends RuntimeException {
    
    private final HttpStatus status;
    private final ErrorType errorType;

    protected BetterMeException(String message, HttpStatus status, ErrorType errorType) {
        this(message, null, status, errorType);
    }

    protected BetterMeException(String message, Throwable cause, HttpStatus status, ErrorType errorType) {
        super(message, cause);
        this.status = status;
        this.errorType = errorType;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public ErrorType getErrorType() {
        return errorType;
    }
    
}
