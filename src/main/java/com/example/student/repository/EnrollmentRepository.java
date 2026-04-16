package com.example.student.repository;

import com.example.student.entity.Enrollment;
import com.example.student.repository.base.BaseRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Component
public interface EnrollmentRepository extends BaseRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
    Optional<Enrollment> findByStudentIdAndCourseIdAndIsDeletedFalse(Long studentId, Long courseId);
}
