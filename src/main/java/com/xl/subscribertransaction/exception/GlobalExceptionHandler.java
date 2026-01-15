package com.xl.subscribertransaction.exception;

import com.xl.subscribertransaction.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<?>> handleUnauthorized(
            UnauthorizedException ex) {
        return ResponseEntity.status(401)
                .body(ApiResponse.failed("02", ex.getMessage()));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(
            NotFoundException ex) {
        return ResponseEntity.status(404)
                .body(ApiResponse.failed("01", ex.getMessage()));
    }
}

