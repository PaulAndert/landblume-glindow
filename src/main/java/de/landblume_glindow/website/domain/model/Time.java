package de.landblume_glindow.website.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class Time {
    private Long timeId;
    private LocalDate activFrom;
    private LocalDate activUntil;
    private String monday;
    private String tuesday;
    private String wednesday;
    private String thursday;
    private String friday;
    private String saturday;
    private String sunday;
}
