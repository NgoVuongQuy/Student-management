package com.example.student.entity;

import com.example.student.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "enrollments")
public class Enrollment extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "semester_name", nullable = false)
    private String semesterName;

    @Column(name = "academic_year", nullable = false)
    private String academicYear;

    @Column(name = "enrollment_date", nullable = false)
    private LocalDateTime enrollmentDate;

    @PrePersist
    @Override
    protected void onCreate() {
        super.onCreate();
        enrollmentDate = LocalDateTime.now();
    }
}

