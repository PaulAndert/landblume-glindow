package de.landblume_glindow.website.boundary.configurator;

import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import de.landblume_glindow.website.domain.port.input.HomepageInputPort;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;
import de.landblume_glindow.website.domain.usecase.VacationUseCaseCreatorFactory;

@Configuration
public class VacationUseCaseConfigurator {
    
    @Bean
    public HomepageInputPort vacationInputPort(
            CategoryOutputPort categoryOutputPort,
            ImageOutputPort imageOutputPort,
            TimeOutputPort timeOutputPort,
            VacationOutputPort vacationOutputPort) {
        return VacationUseCaseCreatorFactory.createVacationInputPort(
                categoryOutputPort,
                imageOutputPort,
                timeOutputPort,
                vacationOutputPort);
    }
}
