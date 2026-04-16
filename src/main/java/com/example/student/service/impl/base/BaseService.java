package com.example.student.service.impl.base;

import com.example.student.dto.base.BaseDto;
import org.springframework.data.domain.Page;

public interface BaseService<D extends BaseDto> {
    Page<D> getAll(int page, int size);
    D getById(Long id);
    void create(D dto);
    void update(Long id, D dto);
    void delete(Long id);
}
