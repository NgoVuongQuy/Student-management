package com.example.student.service.impl;

import com.example.student.dto.EnrollmentDto;
import com.example.student.entity.Enrollment;
import com.example.student.entity.Student;
import com.example.student.entity.Course;
import com.example.student.exception.enrollment.EnrollmentException;
import com.example.student.mapper.EnrollmentMapper;
import com.example.student.repository.EnrollmentRepository;
import com.example.student.repository.StudentRepository;
import com.example.student.repository.CourseRepository;
import com.example.student.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper enrollmentMapper;

    @Override
    public List<EnrollmentDto> getEnrollmentsByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId)
                .stream()
                .filter(enrollment -> !enrollment.getIsDeleted() && !enrollment.getCourse().getIsDeleted())
                .map(enrollmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int getActiveEnrollmentCountByCourseId(Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
        int count = 0;
        for(Enrollment enrollment : enrollments) {
            if(!enrollment.getIsDeleted() && !enrollment.getStudent().getIsDeleted()) {
                count++;
            }
        }
        return count;
    }

    @Override
    @Transactional
    public EnrollmentDto createEnroll(EnrollmentDto enrollmentDto) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(
                enrollmentDto.getStudentId(),
                enrollmentDto.getCourseId())) {
            throw new EnrollmentException("Student is already enrolled in this course");
        }

        Student student = studentRepository.findById(enrollmentDto.getStudentId())
                .orElseThrow(() -> new EnrollmentException("Student not found"));

        Course course = courseRepository.findById(enrollmentDto.getCourseId())
                .orElseThrow(() -> new EnrollmentException("Course not found"));

        Enrollment enrollment = enrollmentMapper.toEntity(enrollmentDto);
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setIsDeleted(false);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return enrollmentMapper.toDto(savedEnrollment);
    }

    @Override
    @Transactional
    public void withdrawFromCourse(Long studentId, Long courseId) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseIdAndIsDeletedFalse(
                        studentId, courseId)
                .orElseThrow(() -> new EnrollmentException("Enrollment not found"));

        enrollment.setIsDeleted(true);
        enrollmentRepository.save(enrollment);
    }
}
