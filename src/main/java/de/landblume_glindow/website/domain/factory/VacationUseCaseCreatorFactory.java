package de.landblume_glindow.website.domain.factory;

import de.landblume_glindow.website.domain.port.input.VacationInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;
import de.landblume_glindow.website.domain.usecase.VacationInputAdapter;

public final class VacationUseCaseCreatorFactory {
    private VacationUseCaseCreatorFactory() {}

    public static VacationInputPort createVacationInputPort(
            VacationOutputPort vacationOutputPort) {
        return new VacationInputAdapter(
                vacationOutputPort);
    }
}
