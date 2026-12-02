package de.landblume_glindow.website.store.mapper;

import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.store.entity.CategoryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryEntityMapper {
    CategoryEntity toEntity(Category domain);

    Category toDomain(CategoryEntity entity);
}