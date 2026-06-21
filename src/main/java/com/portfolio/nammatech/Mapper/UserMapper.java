package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Model.UserDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper extends BaseMapper<User, UserDto> {

    @Mapping(source = "role.id", target = "roleId")
    @Mapping(source = "profile.id", target = "profileId")
    @Override
    UserDto toDto(User entity);

    @Mapping(source = "role.id", target = "roleId")
    @Mapping(source = "profile.id", target = "profileId")
    @Override
    List<UserDto> toDtos(List<User> entities);

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "profile", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Override
    User toEntity(UserDto dto);

    @Override
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "profile", ignore = true)
    @Mapping(target = "password", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(UserDto dto, @MappingTarget User entity);
}
