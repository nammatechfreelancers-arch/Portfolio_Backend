package com.portfolio.nammatech.Mapper;

import org.mapstruct.MappingTarget;

import java.util.List;

public interface BaseMapper<E, D> {

    D toDto(E entity);

    List<D> toDtos(List<E> entities);

    E toEntity(D dto);

    void updateEntityFromDto(D dto, @MappingTarget E entity);
}
