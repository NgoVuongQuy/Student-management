package com.example.student.controller;

import com.example.student.controller.base.BaseViewController;
import com.example.student.dto.CourseDto;
import com.example.student.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseViewController extends BaseViewController<CourseDto> {

    private final CourseService courseService;

    @Override
    protected Page<CourseDto> getAll(int page, int size) {
        return courseService.getAll(page, size);
    }

    @Override
    protected CourseDto getById(Long id) {
        return courseService.getById(id);
    }

    @Override
    protected void create(CourseDto dto) {
        courseService.create(dto);
    }

    @Override
    protected void update(Long id, CourseDto dto) {
        courseService.update(id, dto);
    }

    @Override
    protected void delete(Long id) {
        courseService.delete(id);
    }

    @Override
    protected String getListViewPath() {
        return "courses/course-list";
    }

    @Override
    protected String getAddViewPath() {
        return "courses/course-add";
    }

    @Override
    protected String getEditViewPath() {
        return "courses/course-edit";
    }

    @Override
    protected String getTableFragmentPath() {
        return "courses/course-list :: courseTable";
    }

    @Override
    protected String getEntityName() {
        return "course";
    }

    @Override
    protected CourseDto createNewInstance() {
        return new CourseDto();
    }

    @Override
    protected Long getId(CourseDto dto) {
        return dto.getId();
    }
}

