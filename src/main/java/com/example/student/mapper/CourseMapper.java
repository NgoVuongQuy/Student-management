package com.example.student.mapper;

import com.example.student.dto.CourseDto;
import com.example.student.entity.Course;
import com.example.student.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CourseMapper extends BaseMapper<Course, CourseDto> {
}

