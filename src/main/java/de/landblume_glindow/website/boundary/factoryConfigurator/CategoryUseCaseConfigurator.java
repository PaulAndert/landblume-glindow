package de.landblume_glindow.website.boundary.factoryConfigurator;

import de.landblume_glindow.website.domain.factory.CategoryUseCaseCreatorFactory;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryUseCaseConfigurator {
    @Bean
    public CategoryInputPort categoryInputPort(
            CategoryOutputPort categoryOutputPort) {
        return CategoryUseCaseCreatorFactory.createCategoryInputPort(
                categoryOutputPort);
    }
}
