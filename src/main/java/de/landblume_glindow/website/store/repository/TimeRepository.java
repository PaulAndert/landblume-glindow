package de.landblume_glindow.website.store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import de.landblume_glindow.website.store.entity.TimeEntity;

@Repository
public interface TimeRepository extends JpaRepository<TimeEntity, Long> {
    @Query("""
    SELECT t FROM TimeEntity t
    WHERE t.activFrom <= CURRENT_TIMESTAMP
    AND t.activUntil >= CURRENT_TIMESTAMP
    """)
    List<TimeEntity> loadMatchingTimes();
}