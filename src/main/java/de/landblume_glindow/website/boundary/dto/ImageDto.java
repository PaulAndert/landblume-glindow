package de.landblume_glindow.website.boundary.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class ImageDto {
    private Long imageId;
    private String filename;
    private String description;
    private LocalDate datum;
    private Long categoryId;
}
