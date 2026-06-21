package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Model.SkillDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SkillMapper extends BaseMapper<Skill, SkillDto> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    SkillDto toDto(Skill entity);

    @Mapping(source = "user.id", target = "userId")
    @Override
    List<SkillDto> toDtos(List<Skill> entities);

    @Mapping(target = "user", ignore = true)
    @Override
    Skill toEntity(SkillDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(SkillDto dto, @MappingTarget Skill entity);
}
