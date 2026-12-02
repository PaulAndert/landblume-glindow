package de.landblume_glindow.website.domain.usecase;

import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
public class ImageInputAdapter implements ImageInputPort {
    private final ImageOutputPort imageOutputPort;

    @Override
    public Image loadImageById(Long imageId) {
        return imageOutputPort.loadImageById(imageId);
    }

    @Override
    public List<Image> loadMatchingImagesByCategoryId(Long categoryId) {
        return imageOutputPort.loadMatchingImagesByCategoryId(categoryId);
    }

    @Override
    public void uploadImage(MultipartFile image, Long categoryId, String description) {
        // datei sichern
        imageOutputPort.saveImage(Image.builder()
                .filename("TODO.png")
                .description(description)
                .datum(LocalDate.now())
                .categoryId(categoryId)
                .build());
    }
}
