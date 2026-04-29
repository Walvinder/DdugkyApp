package com.ddugky.cbtApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;

@ControllerAdvice
public class GlobalExceptionHandler {

    //Completely empty body OR unreadable body
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex) {

        String message = ex.getMessage();

        if (message != null && message.contains("Required request body is missing")) {
            return ResponseEntity.ok(
                    new ApiResponse(200, "Empty answer details submitted")
            );
        }

        return ResponseEntity.ok(
                new ApiResponse(200, "Invalid request body")
        );
    }

    // Field validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        return ResponseEntity.ok(
                new ApiResponse(200, errorMessage)
        );
    }
}
