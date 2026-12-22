package de.landblume_glindow.website.boundary.mapper;

import de.landblume_glindow.website.boundary.dto.AdminResponseDto;
import de.landblume_glindow.website.domain.model.AdminResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdminResponseDtoMapper {
    AdminResponseDto toDto(AdminResponse domain);
}