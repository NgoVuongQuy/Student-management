package com.example.student.repository;

import com.example.student.entity.Course;
import com.example.student.repository.base.BaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends BaseRepository<Course, Long> {
    boolean existsByCode(String code);
}
