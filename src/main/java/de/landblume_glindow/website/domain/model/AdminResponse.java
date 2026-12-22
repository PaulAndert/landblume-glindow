package de.landblume_glindow.website.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdminResponse {
    boolean success;
    String message;
}
