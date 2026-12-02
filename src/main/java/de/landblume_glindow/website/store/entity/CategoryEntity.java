package de.landblume_glindow.website.store.entity;

import lombok.*;
import jakarta.persistence.*;

@Builder
@Data
@Entity
@Table(name = "cat_category")
@NoArgsConstructor
@AllArgsConstructor
public class CategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cat_id", nullable = false, unique = true)
    private long categoryId;

    @Column(name = "name")
    private String name;

}
