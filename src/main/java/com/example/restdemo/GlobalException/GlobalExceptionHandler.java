package com.example.restdemo.GlobalException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.restdemo.GlobalException.CustomExceptions.NegativeAgeException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NegativeAgeException.class)
    public ResponseEntity<String> handleNegativeAgeException(Exception ex) {
        return ResponseEntity.status(400).body("Age cannot be negative.");
    }
}