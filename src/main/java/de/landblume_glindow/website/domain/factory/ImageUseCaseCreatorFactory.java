package de.landblume_glindow.website.domain.factory;

import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.usecase.ImageInputAdapter;

public class ImageUseCaseCreatorFactory {
    private ImageUseCaseCreatorFactory() {}

    public static ImageInputPort createImageInputPort(
            ImageOutputPort imageOutputPort) {
        return new ImageInputAdapter(imageOutputPort);
    }
}
