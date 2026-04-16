package com.example.student.mapper;

import com.example.student.dto.StudentDto;
import com.example.student.entity.Student;
import com.example.student.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface StudentMapper extends BaseMapper<Student, StudentDto> {
}