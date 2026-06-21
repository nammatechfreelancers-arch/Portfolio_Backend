package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.Certification;
import com.portfolio.nammatech.Model.CertificationDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CertificationMapper extends BaseMapper<Certification, CertificationDto> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    CertificationDto toDto(Certification entity);

    @Mapping(source = "user.id", target = "userId")
    @Override
    List<CertificationDto> toDtos(List<Certification> entities);

    @Mapping(target = "user", ignore = true)
    @Override
    Certification toEntity(CertificationDto dto);

    @Override
    @Mapping(target = "user", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(CertificationDto dto, @MappingTarget Certification entity);
}
