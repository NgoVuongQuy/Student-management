package com.example.student.mapper;

import com.example.student.dto.EnrollmentDto;
import com.example.student.entity.Enrollment;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {StudentMapper.class, CourseMapper.class})
public interface EnrollmentMapper {
    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "courseId", source = "course.id")
    @Mapping(target = "studentName", source = "student.name")
    @Mapping(target = "studentCode", source = "student.code")
    @Mapping(target = "courseName", source = "course.name")
    @Mapping(target = "courseCode", source = "course.code")
    EnrollmentDto toDto(Enrollment enrollment);

    @Mapping(target = "student.id", source = "studentId")
    @Mapping(target = "course.id", source = "courseId")
    Enrollment toEntity(EnrollmentDto enrollmentDto);
}
