package com.example.student.mapper.base;

import org.mapstruct.MappingTarget;

public interface BaseMapper<E, D> {
    D toDto(E e);
    E toEntity(D dto);
    void updateFromDto(D dto, @MappingTarget E e);
}
