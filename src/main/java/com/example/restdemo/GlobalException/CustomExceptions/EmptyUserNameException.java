package com.example.restdemo.GlobalException.CustomExceptions;

public class EmptyUserNameException extends RuntimeException {
    public EmptyUserNameException(String message) {
        super(message);
    }
}
