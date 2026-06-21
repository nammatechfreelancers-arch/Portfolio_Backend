package com.portfolio.nammatech.Mapper;

import com.portfolio.nammatech.Entity.ContactMessage;
import com.portfolio.nammatech.Model.ContactMessageDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContactMessageMapper extends BaseMapper<ContactMessage, ContactMessageDto> {

    @Override
    ContactMessageDto toDto(ContactMessage entity);

    @Override
    List<ContactMessageDto> toDtos(List<ContactMessage> entities);

    @Override
    ContactMessage toEntity(ContactMessageDto dto);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ContactMessageDto dto, @MappingTarget ContactMessage entity);
}
