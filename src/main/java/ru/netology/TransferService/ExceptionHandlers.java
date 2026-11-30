package ru.netology.TransferService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlers {
    private int counter = 0;
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> exeptionIllegalArgument(IllegalArgumentException iae) {
        counter++;
        return ResponseEntity.badRequest()
                .body(new ErrorResponse(iae.getMessage(), counter));
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> exeptionIllegalState(IllegalStateException ise) {
        counter++;
        return ResponseEntity.badRequest()
                .body(new ErrorResponse(ise.getMessage(), counter));
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> exeptionInternalServerError(Exception exc) {
        counter++;
        return ResponseEntity.internalServerError()
                .body(new ErrorResponse(exc.getMessage(), counter));
    }
}
