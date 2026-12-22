package de.landblume_glindow.website.domain.port.input;

import java.time.LocalDate;
import java.util.List;

import de.landblume_glindow.website.domain.model.*;

public interface VacationInputPort {
    List<Vacation> loadMatchingVacations();

    AdminResponse saveDefaultVacation(LocalDate from, LocalDate until);
}
