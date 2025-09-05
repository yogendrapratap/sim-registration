package com.gap.learning.simregistration.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;



import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class SimRegistrationExceptionHandler {

    @ExceptionHandler(RegistrationException.class)
    public ResponseEntity<RegistrationExceptionMessage> handleValidationException(RegistrationException ex) {
        RegistrationExceptionMessage message =
                new RegistrationExceptionMessage(ex.getMessage(),
                        "Invalid request",
                        HttpStatus.BAD_REQUEST.toString());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RegistrationExceptionMessage> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );

        RegistrationExceptionMessage message =
                new RegistrationExceptionMessage("Method Argument Not Valid Exception",
                        errors.get(errors.keySet().iterator().next()),
                        HttpStatus.BAD_REQUEST.toString());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
    }

}
