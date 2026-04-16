package com.example.student.dto;

import com.example.student.dto.base.BaseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class EnrollmentDto extends BaseDto {
    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Course ID is required")
    private Long courseId;

    @NotBlank(message = "Semester is required")
    private String semesterName;

    @NotNull(message = "Academic year is required")
    private String academicYear;

    private LocalDateTime enrollmentDate;

    private String studentName;
    private String studentCode;
    private String courseName;
    private String courseCode;
}
