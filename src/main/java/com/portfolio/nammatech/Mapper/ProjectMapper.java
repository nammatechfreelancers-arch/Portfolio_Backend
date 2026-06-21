package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Project;
import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Model.ProjectDto;
import org.mapstruct.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ProjectMapper extends BaseMapper<Project, ProjectDto> {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(target = "skillIds", expression = "java(toSkillIds(entity.getSkills()))")
    @Override
    ProjectDto toDto(Project entity);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(target = "skillIds", expression = "java(toSkillIds(entity.getSkills()))")
    @Override
    List<ProjectDto> toDtos(List<Project> entities);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "skills", ignore = true)
    @Override
    Project toEntity(ProjectDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "skills", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ProjectDto dto, @MappingTarget Project entity);

    default Set<Long> toSkillIds(Set<Skill> skills) {
        if (skills == null) return null;
        return skills.stream().map(Skill::getId).collect(Collectors.toSet());
    }
}
