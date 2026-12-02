package de.landblume_glindow.website.boundary.mapper;

import de.landblume_glindow.website.boundary.dto.ImageDto;
import de.landblume_glindow.website.domain.model.Image;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ImageDtoMapper {
    Image toDomain(ImageDto dto);

    ImageDto toDto(Image domain);
}