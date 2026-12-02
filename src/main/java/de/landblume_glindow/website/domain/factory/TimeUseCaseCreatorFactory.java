package de.landblume_glindow.website.domain.factory;

import de.landblume_glindow.website.domain.port.input.TimeInputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import de.landblume_glindow.website.domain.usecase.TimeInputAdapter;

public class TimeUseCaseCreatorFactory {
    private TimeUseCaseCreatorFactory() {}

    public static TimeInputPort createTimeInputPort(
            TimeOutputPort timeOutputPort) {
        return new TimeInputAdapter(timeOutputPort);
    }
}
