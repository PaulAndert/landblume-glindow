package de.landblume_glindow.website.domain.usecase;

import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.domain.port.input.TimeInputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class TimeInputAdapter implements TimeInputPort {
    private final TimeOutputPort timeOutputPort;

    @Override
    public List<Time> loadMatchingTimes() {
        return timeOutputPort.loadMatchingTimes();
    }
}
