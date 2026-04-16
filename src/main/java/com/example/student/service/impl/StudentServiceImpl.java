package com.example.student.service.impl;

import com.example.student.dto.StudentDto;
import com.example.student.entity.Student;
import com.example.student.exception.student.StudentAlreadyExistsException;
import com.example.student.exception.student.StudentNotFoundException;
import com.example.student.mapper.StudentMapper;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public Page<StudentDto> getAll(int page, int size) {
        Page<Student> studentPage = studentRepository.findAllActive(PageRequest.of(page, size));
        return studentPage.map(studentMapper::toDto);
    }

    @Override
    public StudentDto getById(Long id) {
        return studentRepository.findById(id)
                .map(studentMapper::toDto)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    @Override
    @Transactional
    public void create(StudentDto studentDto) {
        if (studentRepository.existsByCode(studentDto.getCode())) {
            throw new StudentAlreadyExistsException("Student already exists with code: " + studentDto.getCode());
        }

        Student student = studentMapper.toEntity(studentDto);
        studentRepository.save(student);
    }

    @Override
    @Transactional
    public void update(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        if (!student.getCode().equals(studentDto.getCode()) &&
                studentRepository.existsByCode(studentDto.getCode())) {
            throw new StudentAlreadyExistsException("Student already exists with code: " + studentDto.getCode());
        }

        studentMapper.updateFromDto(studentDto, student);
        studentRepository.save(student);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        student.setIsDeleted(true);
        studentRepository.save(student);
    }
}