package de.landblume_glindow.website.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Image {
    private long imageId;
    private String name;
    private String description;
    private String datum;
    private long categoryId;
}
