package de.landblume_glindow.website.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Builder
@Data
@Entity
@Table(name = "img_image")
@NoArgsConstructor
@AllArgsConstructor
public class ImageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "img_id", nullable = false, unique = true)
    private Long imageId;

    @Column(name = "filename")
    private String filename;

    @Column(name = "description")
    private String description;

    @Column(name = "datum")
    private LocalDate datum;

    @Column(name = "cat_id")
    private Long categoryId;

}
