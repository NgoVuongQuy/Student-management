package com.example.student.service;

import com.example.student.dto.EnrollmentDto;
import java.util.List;

public interface EnrollmentService {
    List<EnrollmentDto> getEnrollmentsByStudentId(Long studentId);
    EnrollmentDto createEnroll(EnrollmentDto enrollmentDto);
    void withdrawFromCourse(Long studentId, Long courseId);
    int getActiveEnrollmentCountByCourseId(Long courseId);
}
