package de.landblume_glindow.website.store.mapper;

import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.store.entity.ImageEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ImageEntityMapper {
    ImageEntity toEntity(Image domain);

    Image toDomain(ImageEntity entity);
}