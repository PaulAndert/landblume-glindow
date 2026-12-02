package de.landblume_glindow.website.domain.port.input;

import java.util.List;

import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.domain.model.Vacation;

public interface VacationInputPort {
    List<Vacation> loadMatchingVacations();
}
