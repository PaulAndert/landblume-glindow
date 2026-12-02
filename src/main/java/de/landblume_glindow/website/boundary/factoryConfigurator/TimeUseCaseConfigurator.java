package de.landblume_glindow.website.boundary.factoryConfigurator;

import de.landblume_glindow.website.domain.factory.TimeUseCaseCreatorFactory;
import de.landblume_glindow.website.domain.port.input.TimeInputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TimeUseCaseConfigurator {
    @Bean
    public TimeInputPort timeInputPort(
            TimeOutputPort timeOutputPort) {
        return TimeUseCaseCreatorFactory.createTimeInputPort(
                timeOutputPort);
    }
}
