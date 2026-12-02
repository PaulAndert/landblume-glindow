package de.landblume_glindow.website.boundary.factoryConfigurator;

import de.landblume_glindow.website.domain.factory.ImageUseCaseCreatorFactory;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ImageUseCaseConfigurator {
    @Bean
    public ImageInputPort imageInputPort(
            ImageOutputPort imageOutputPort) {
        return ImageUseCaseCreatorFactory.createImageInputPort(
                imageOutputPort);
    }
}
