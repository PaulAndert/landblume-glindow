package de.landblume_glindow.website.domain.port.output;

import de.landblume_glindow.website.domain.model.Image;

import java.util.List;

public interface ImageOutputPort {
    Image loadImageById(Long imageId);

    List<Image> loadMatchingImagesByCategoryId(Long categoryId);

    Image saveImage(Image image);
}
