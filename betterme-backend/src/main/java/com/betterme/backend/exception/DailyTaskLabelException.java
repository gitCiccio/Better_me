package com.betterme.backend.exception;


import org.springframework.http.HttpStatus;

import com.betterme.backend.enumeration.ErrorType;

public class DailyTaskLabelException extends BetterMeException {

    public DailyTaskLabelException(String message, HttpStatus status, ErrorType errorType) {
        super(message, status, errorType);
    }

    public DailyTaskLabelException(String message, Throwable cause, HttpStatus status, ErrorType errorType) {
        super(message, cause, status, errorType);
    }

}
