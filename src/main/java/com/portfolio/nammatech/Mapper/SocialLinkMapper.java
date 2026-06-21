package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.SocialLink;
import com.portfolio.nammatech.Model.SocialLinkDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocialLinkMapper extends BaseMapper<SocialLink, SocialLinkDto> {

    @Mapping(source = "profile.id", target = "profileId")
    @Override
    SocialLinkDto toDto(SocialLink entity);

    @Mapping(source = "profile.id", target = "profileId")
    @Override
    List<SocialLinkDto> toDtos(List<SocialLink> entities);

    @Mapping(target = "profile", ignore = true)
    @Override
    SocialLink toEntity(SocialLinkDto dto);

    @Override
    @Mapping(target = "profile", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(SocialLinkDto dto, @MappingTarget SocialLink entity);
}
