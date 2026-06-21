package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.PortfolioSetting;
import com.portfolio.nammatech.Model.PortfolioSettingDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PortfolioSettingMapper extends BaseMapper<PortfolioSetting, PortfolioSettingDto> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    PortfolioSettingDto toDto(PortfolioSetting entity);

    @Mapping(source = "user.id", target = "userId")
    @Override
    List<PortfolioSettingDto> toDtos(List<PortfolioSetting> entities);

    @Mapping(target = "user", ignore = true)
    @Override
    PortfolioSetting toEntity(PortfolioSettingDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(PortfolioSettingDto dto, @MappingTarget PortfolioSetting entity);
}
