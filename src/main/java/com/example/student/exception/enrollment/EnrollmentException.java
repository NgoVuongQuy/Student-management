package com.example.student.exception.enrollment;

import com.example.student.exception.base.BusinessException;

public class EnrollmentException extends BusinessException {
    public EnrollmentException(String message) {
        super(message);
    }
}