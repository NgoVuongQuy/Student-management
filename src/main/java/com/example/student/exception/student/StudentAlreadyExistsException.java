package com.example.student.exception.student;

import com.example.student.exception.base.AlreadyExistsException;

public class StudentAlreadyExistsException extends AlreadyExistsException {
    public StudentAlreadyExistsException(String message) {
        super(message);
    }
}
