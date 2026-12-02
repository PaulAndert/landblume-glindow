package de.landblume_glindow.website.boundary.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryDto {
    private Long categoryId;
    private String name;
    private String displayName;
}
