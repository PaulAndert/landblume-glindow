package de.landblume_glindow.website.domain.usecase;

import de.landblume_glindow.website.domain.port.input.HomepageInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;

public final class VacationUseCaseCreatorFactory {
    private VacationUseCaseCreatorFactory() {}

    public static HomepageInputPort createVacationInputPort(
            CategoryOutputPort categoryOutputPort,
            ImageOutputPort imageOutputPort,
            TimeOutputPort timeOutputPort,
            VacationOutputPort vacationOutputPort) {
        return new HomepageInputAdapter(
                categoryOutputPort,
                imageOutputPort,
                timeOutputPort,
                vacationOutputPort);
    }
}
