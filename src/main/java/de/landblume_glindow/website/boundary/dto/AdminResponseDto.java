package de.landblume_glindow.website.boundary.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdminResponseDto {
    boolean success;
    String message;
}
