package com.betterme.backend.exception;

import org.springframework.http.HttpStatus;

import com.betterme.backend.enumeration.ErrorType;

public class TaskLabelException extends BetterMeException {

    public TaskLabelException(String message, HttpStatus status, ErrorType errorType) {
        super(message, status, errorType);
    }

    public TaskLabelException(String message, Throwable cause, HttpStatus status, ErrorType errorType) {
        super(message, cause, status, errorType);
    }
    
}
