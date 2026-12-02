package de.landblume_glindow.website.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class Image {
    private Long imageId;
    private String filename;
    private String description;
    private LocalDate datum;
    private Long categoryId;
}
