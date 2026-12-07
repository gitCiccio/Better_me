package com.betterme.backend.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.betterme.backend.dto.request.response.ErrorResponse;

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
            log.error("Errore lato server | status={} | tipo={}",
                    status.value(), errorType, exception);

            return ResponseEntity.status(status)
                    .body(new ErrorResponse(errorType, "Errore interno del server.", path));
        }

        log.info("Richiesta rifiutata | status={} | tipo={}",
                status.value(), errorType);

        return ResponseEntity.status(status)
                .body(new ErrorResponse(errorType, exception.getMessage(), path));
    }
}
