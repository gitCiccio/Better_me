package com.betterme.backend.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.betterme.backend.dto.request.response.ErrorResponse;
import com.betterme.backend.enumeration.LogEvent;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BetterMeException.class)
    public ResponseEntity<ErrorResponse> handleBetterMeException(
            BetterMeException exception) {
        var status = exception.getStatus();
        var errorType = exception.getErrorType();
        var path = exception.getStackTrace()[0].toString();

        if (status.is5xxServerError()) {
            log.error(LogEvent.SERVER_ERROR.format(), status.value(), errorType, path, exception);

            return ResponseEntity.status(status)
                    .body(new ErrorResponse(errorType, "Errore interno del server.", path));
        }

        log.info(LogEvent.REQUEST_REJECTED.format(), status.value(), errorType, path);

        return ResponseEntity.status(status)
                .body(new ErrorResponse(errorType, exception.getMessage(), path));
    }
}
