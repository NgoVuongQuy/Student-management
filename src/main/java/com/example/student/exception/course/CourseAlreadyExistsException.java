package com.example.student.exception.course;

import com.example.student.exception.base.AlreadyExistsException;

public class CourseAlreadyExistsException extends AlreadyExistsException {
    public CourseAlreadyExistsException(String message) {
        super(message);
    }
}
