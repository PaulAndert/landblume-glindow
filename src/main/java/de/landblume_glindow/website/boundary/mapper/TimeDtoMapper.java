package de.landblume_glindow.website.boundary.mapper;

import de.landblume_glindow.website.boundary.dto.TimeDto;
import de.landblume_glindow.website.domain.model.Time;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TimeDtoMapper {
    Time toDomain(TimeDto dto);

    TimeDto toDto(Time domain);
}