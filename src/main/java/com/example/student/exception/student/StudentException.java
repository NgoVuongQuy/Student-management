package com.example.student.exception.student;

import com.example.student.exception.base.BusinessException;

public class StudentException extends BusinessException {
    public StudentException(String message) {
        super(message);
    }
}
