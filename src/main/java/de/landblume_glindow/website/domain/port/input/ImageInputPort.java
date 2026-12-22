package de.landblume_glindow.website.domain.port.input;

import de.landblume_glindow.website.domain.model.AdminResponse;
import de.landblume_glindow.website.domain.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ImageInputPort {
    Image loadImageById(Long imageId);

    List<Image> loadMatchingImagesByCategoryId(Long categoryId);

    AdminResponse uploadImage(MultipartFile image, Long categoryId, String description);
}
