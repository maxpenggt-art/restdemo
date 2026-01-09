package com.example.restdemo.GlobalException.CustomExceptions;

public class NegativeSalaryException extends RuntimeException {
    public NegativeSalaryException(String message) {
        super(message);
    }
}
