package de.landblume_glindow.website.domain.port.output;

import java.time.LocalDate;
import java.util.List;

import de.landblume_glindow.website.domain.model.Vacation;

public interface VacationOutputPort {
    List<Vacation> loadMatchingVacations();

    void saveVacation(Vacation vacation);
}
