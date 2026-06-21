package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Education;
import com.portfolio.nammatech.Model.EducationDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EducationMapper extends BaseMapper<Education, EducationDto> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    EducationDto toDto(Education entity);

    @Mapping(source = "user.id", target = "userId")
    @Override
    List<EducationDto> toDtos(List<Education> entities);

    @Mapping(target = "user", ignore = true)
    @Override
    Education toEntity(EducationDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(EducationDto dto, @MappingTarget Education entity);
}
