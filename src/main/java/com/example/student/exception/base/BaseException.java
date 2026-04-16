package com.example.student.exception.base;

public abstract class BaseException extends RuntimeException {
    public BaseException(String message) {
        super(message);
    }
}