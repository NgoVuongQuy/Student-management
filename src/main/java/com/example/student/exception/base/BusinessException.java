package com.example.student.exception.base;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public abstract class BusinessException extends BaseException {
    public BusinessException(String message) {
        super(message);
    }
}