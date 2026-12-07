package com.betterme.backend.exception;

import org.springframework.http.HttpStatus;

import com.betterme.backend.enumeration.ErrorType;

public class DailyTaskException extends BetterMeException {

    public DailyTaskException(String message, HttpStatus status, ErrorType errorType) {
        super(message, status, errorType);
    }

    public DailyTaskException(String message, Throwable cause, HttpStatus status, ErrorType errorType) {
        super(message, cause, status, errorType);
    }
    
}
