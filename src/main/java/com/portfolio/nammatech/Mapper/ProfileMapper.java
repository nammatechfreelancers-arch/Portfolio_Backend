package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Profile;
import com.portfolio.nammatech.Model.ProfileDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProfileMapper extends BaseMapper<Profile, ProfileDto> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    ProfileDto toDto(Profile entity);

    @Mapping(source = "user.id", target = "userId")
    @Override
    List<ProfileDto> toDtos(List<Profile> entities);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "socialLinks", ignore = true)
    @Override
    Profile toEntity(ProfileDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "socialLinks", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ProfileDto dto, @MappingTarget Profile entity);
}
