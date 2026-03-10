package com.vibe.inventory.common.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        LocalDateTime timestamp,
        String code,
        String message,
        List<FieldValidationError> errors
) {

    public static ErrorResponse of(ErrorCode errorCode, String message) {
        return new ErrorResponse(LocalDateTime.now(), errorCode.getCode(), message, List.of());
    }

    public static ErrorResponse of(ErrorCode errorCode, String message, List<FieldValidationError> errors) {
        return new ErrorResponse(LocalDateTime.now(), errorCode.getCode(), message, errors);
    }

    public record FieldValidationError(String field, String reason) {
    }
}
