package de.landblume_glindow.website.domain.port.input;

import de.landblume_glindow.website.domain.model.Time;

import java.util.List;

public interface TimeInputPort {
    List<Time> loadMatchingTimes();
}
