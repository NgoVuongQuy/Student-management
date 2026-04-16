package com.example.student.service.impl.base;

import com.example.student.dto.base.BaseDto;
import com.example.student.exception.base.NotFoundException;
import com.example.student.mapper.base.BaseMapper;
import com.example.student.repository.base.BaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RequiredArgsConstructor
public abstract class BaseServiceImpl<E, D extends BaseDto> implements BaseService<D> {
    protected final BaseRepository<E, Long> repository;
    protected final BaseMapper<E, D> mapper;

    @Override
    public Page<D> getAll(int page, int size) {
        Page<E> entityPage = repository.findAllActive(PageRequest.of(page, size));
        return entityPage.map(mapper::toDto);
    }

    @Override
    public D getById(Long id) {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> getNotFoundException(id));
    }

    @Override
    @Transactional
    public void create(D dto) {
        validateCreate(dto);
        E entity = mapper.toEntity(dto);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void update(Long id, D dto) {
        E entity = repository.findById(id)
                .orElseThrow(() -> getNotFoundException(id));

        validateUpdate(entity, dto);
        mapper.updateFromDto(dto, entity);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        E entity = repository.findById(id)
                .orElseThrow(() -> getNotFoundException(id));

        setSoftDelete(entity);
        repository.save(entity);
    }

    // Abstract methods for child classes
    protected abstract NotFoundException getNotFoundException(Long id);
    protected abstract void validateCreate(D dto);
    protected abstract void validateUpdate(E entity, D dto);
    protected abstract void setSoftDelete(E entity);
}
