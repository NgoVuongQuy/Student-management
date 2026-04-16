package com.example.student.exception.course;

import com.example.student.exception.base.NotFoundException;

public class CourseNotFoundException extends NotFoundException {
    public CourseNotFoundException(String message) {
        super(message);
    }
}