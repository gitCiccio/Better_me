package com.betterme.backend.exception;

import org.springframework.http.HttpStatus;

import com.betterme.backend.enumeration.ErrorType;

public class DailyCheckinException extends BetterMeException {

    public DailyCheckinException(String message, HttpStatus status, ErrorType errorType) {
        super(message, status, errorType);
    }

    public DailyCheckinException(String message, Throwable cause, HttpStatus status, ErrorType errorType) {
        super(message, cause, status, errorType);
    }
    
}
