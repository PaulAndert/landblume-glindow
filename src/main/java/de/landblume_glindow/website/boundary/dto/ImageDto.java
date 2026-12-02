package de.landblume_glindow.website.boundary.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImageDto {
    private long imageId;
    private String name;
    private String description;
    private String datum;
    private long categoryId;
}
