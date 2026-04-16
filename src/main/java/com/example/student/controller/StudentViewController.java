package com.example.student.controller;

import com.example.student.controller.base.BaseViewController;
import com.example.student.dto.StudentDto;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentViewController extends BaseViewController<StudentDto> {

    private final StudentService studentService;

    @Override
    protected Page<StudentDto> getAll(int page, int size) {
        return studentService.getAll(page, size);
    }

    @Override
    protected StudentDto getById(Long id) {
        return studentService.getById(id);
    }

    @Override
    protected void create(StudentDto dto) {
        studentService.create(dto);
    }

    @Override
    protected void update(Long id, StudentDto dto) {
        studentService.update(id, dto);
    }

    @Override
    protected void delete(Long id) {
        studentService.delete(id);
    }

    @Override
    protected String getListViewPath() {
        return "students/student-list";
    }

    @Override
    protected String getAddViewPath() {
        return "students/student-add";
    }

    @Override
    protected String getEditViewPath() {
        return "students/student-edit";
    }

    @Override
    protected String getTableFragmentPath() {
        return "students/student-list :: studentTable";
    }

    @Override
    protected String getEntityName() {
        return "student";
    }

    @Override
    protected StudentDto createNewInstance() {
        return new StudentDto();
    }

    @Override
    protected Long getId(StudentDto dto) {
        return dto.getId();
    }
}