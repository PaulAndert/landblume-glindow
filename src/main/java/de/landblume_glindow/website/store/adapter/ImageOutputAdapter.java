package de.landblume_glindow.website.store.adapter;

import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageOutputAdapter implements ImageOutputPort {
    @Override
    public Image loadImageById(Long imageId) {
        return null;
    }

    @Override
    public List<Image> loadMatchingImagesByCategoryId(Long categoryId) {
        return List.of();
    }
}
