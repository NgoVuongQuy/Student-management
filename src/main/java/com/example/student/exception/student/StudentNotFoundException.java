package com.example.student.exception.student;

import com.example.student.exception.base.NotFoundException;

public class StudentNotFoundException extends NotFoundException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
