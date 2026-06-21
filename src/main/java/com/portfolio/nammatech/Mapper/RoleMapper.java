package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Role;
import com.portfolio.nammatech.Model.RoleDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper extends BaseMapper<Role, RoleDto> {

    @Override
    RoleDto toDto(Role entity);

    @Override
    List<RoleDto> toDtos(List<Role> entities);

    @Override
    Role toEntity(RoleDto dto);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(RoleDto dto, @MappingTarget Role entity);
}
