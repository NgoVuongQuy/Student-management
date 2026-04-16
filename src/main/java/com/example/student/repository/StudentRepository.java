package com.example.student.repository;

import com.example.student.entity.Student;
import com.example.student.repository.base.BaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends BaseRepository<Student, Long> {
    boolean existsByCode(String code);
}