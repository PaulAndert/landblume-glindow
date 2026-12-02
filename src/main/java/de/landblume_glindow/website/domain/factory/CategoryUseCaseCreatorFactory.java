package de.landblume_glindow.website.domain.factory;

import de.landblume_glindow.website.domain.port.input.AdminInputPort;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.usecase.AdminInputAdapter;
import de.landblume_glindow.website.domain.usecase.CategoryInputAdapter;

public class CategoryUseCaseCreatorFactory {
    private CategoryUseCaseCreatorFactory() {}

    public static CategoryInputPort createCategoryInputPort(
            CategoryOutputPort categoryOutputPort) {
        return new CategoryInputAdapter(categoryOutputPort);
    }
}
