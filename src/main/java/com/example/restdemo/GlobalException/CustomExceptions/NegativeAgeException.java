package com.example.restdemo.GlobalException.CustomExceptions;

public class NegativeAgeException extends RuntimeException {
    public NegativeAgeException(String message) {
        super(message);
    }
}
