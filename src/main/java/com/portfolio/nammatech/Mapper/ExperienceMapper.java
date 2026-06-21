package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Experience;
import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Model.ExperienceDto;
import org.mapstruct.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ExperienceMapper extends BaseMapper<Experience, ExperienceDto> {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(target = "skillIds", expression = "java(toSkillIds(entity.getSkills()))")
    @Override
    ExperienceDto toDto(Experience entity);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(target = "skillIds", expression = "java(toSkillIds(entity.getSkills()))")
    @Override
    List<ExperienceDto> toDtos(List<Experience> entities);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "skills", ignore = true)
    @Override
    Experience toEntity(ExperienceDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "skills", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ExperienceDto dto, @MappingTarget Experience entity);

    default Set<Long> toSkillIds(Set<Skill> skills) {
        if (skills == null) return null;
        return skills.stream().map(Skill::getId).collect(Collectors.toSet());
    }
}
