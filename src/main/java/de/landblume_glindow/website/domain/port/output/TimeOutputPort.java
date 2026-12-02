package de.landblume_glindow.website.domain.port.output;

import de.landblume_glindow.website.domain.model.Time;

import java.util.List;

public interface TimeOutputPort {
    List<Time> loadMatchingTimes();
}
