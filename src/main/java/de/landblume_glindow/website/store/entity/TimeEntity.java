package de.landblume_glindow.website.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Builder
@Data
@Entity
@Table(name = "tme_time")
@NoArgsConstructor
@AllArgsConstructor
public class TimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tme_id", nullable = false, unique = true)
    private Long timeId;

    @Column(name = "activ_from")
    private LocalDate activFrom;

    @Column(name = "activ_until")
    private LocalDate activUntil;

    @Column(name = "monday")
    private String monday;

    @Column(name = "tuesday")
    private String tuesday;

    @Column(name = "wednesday")
    private String wednesday;

    @Column(name = "thursday")
    private String thursday;

    @Column(name = "friday")
    private String friday;

    @Column(name = "saturday")
    private String saturday;

    @Column(name = "sunday")
    private String sunday;

}