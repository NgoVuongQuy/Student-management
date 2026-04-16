package com.example.student.service.impl;

import com.example.student.dto.CourseDto;
import com.example.student.entity.Course;
import com.example.student.exception.course.CourseAlreadyExistsException;
import com.example.student.exception.course.CourseNotFoundException;
import com.example.student.mapper.CourseMapper;
import com.example.student.repository.CourseRepository;
import com.example.student.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public Page<CourseDto> getAll(int page, int size) {
        Page<Course> coursePage = courseRepository.findAllActive(PageRequest.of(page, size));
        return coursePage.map(courseMapper::toDto);
    }

    @Override
    public CourseDto getById(Long id) {
        return courseRepository.findById(id)
                .map(courseMapper::toDto)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id: " + id));
    }

    @Override
    @Transactional
    public void create(CourseDto courseDto) {
        if (courseRepository.existsByCode(courseDto.getCode())) {
            throw new CourseAlreadyExistsException("Course already exists with code: " + courseDto.getCode());
        }

        Course course = courseMapper.toEntity(courseDto);
        courseRepository.save(course);
    }

    @Override
    @Transactional
    public void update(Long id, CourseDto courseDto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id: " + id));

        if (!course.getCode().equals(courseDto.getCode()) &&
                courseRepository.existsByCode(courseDto.getCode())) {
            throw new CourseAlreadyExistsException("Course already exists with code: " + courseDto.getCode());
        }

        courseMapper.updateFromDto(courseDto, course);
        courseRepository.save(course);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id: " + id));

        course.setIsDeleted(true);
        courseRepository.save(course);
    }
}

