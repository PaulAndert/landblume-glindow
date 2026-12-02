package de.landblume_glindow.website.domain.model;

import java.time.LocalDate;
import java.util.Date;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Vacation {
    private Long vacationId;
    private String title;
    private String description;
    private LocalDate activFrom;
    private LocalDate activUntil;
}
