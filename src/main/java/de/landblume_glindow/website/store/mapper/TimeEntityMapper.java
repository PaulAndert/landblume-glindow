package de.landblume_glindow.website.store.mapper;

import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.store.entity.TimeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TimeEntityMapper {
    TimeEntity toEntity(Time domain);

    Time toDomain(TimeEntity entity);
}