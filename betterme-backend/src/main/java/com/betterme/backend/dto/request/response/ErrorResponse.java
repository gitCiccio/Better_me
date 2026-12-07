package com.betterme.backend.dto.request.response;

import com.betterme.backend.enumeration.ErrorType;


public record ErrorResponse(ErrorType errorType, String message, String path) {
}
