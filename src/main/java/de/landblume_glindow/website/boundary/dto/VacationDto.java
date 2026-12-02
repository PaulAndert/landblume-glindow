package de.landblume_glindow.website.boundary.dto;

import java.time.LocalDate;
import java.util.Date;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VacationDto {
    private Long vacationId;
    private String title;
    private String description;
    private LocalDate activFrom;
    private LocalDate activUntil;
}
