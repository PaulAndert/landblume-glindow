package de.landblume_glindow.website.boundary.mapper;

import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.domain.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CategoryDtoMapper {
    Category toDomain(CategoryDto dto);

    @Mapping(target = "displayName", source = "name", qualifiedByName = "capitalize")
    CategoryDto toDto(Category domain);

    @Named("capitalize")
    default String capitalize(String name) {
        if (name == null || name.isBlank()) {
            return name;
        }
        return name.substring(0,1).toUpperCase() + name.substring(1).toLowerCase();
    }
}