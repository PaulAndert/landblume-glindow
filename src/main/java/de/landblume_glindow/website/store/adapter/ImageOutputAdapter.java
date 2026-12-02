package de.landblume_glindow.website.store.adapter;

import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.store.entity.ImageEntity;
import de.landblume_glindow.website.store.mapper.CategoryEntityMapper;
import de.landblume_glindow.website.store.mapper.ImageEntityMapper;
import de.landblume_glindow.website.store.repository.CategoryRepository;
import de.landblume_glindow.website.store.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageOutputAdapter implements ImageOutputPort {
    private final ImageRepository imageRepository;
    private final ImageEntityMapper imageEntityMapper;

    @Override
    public Image loadImageById(Long imageId) {
        return imageEntityMapper.toDomain(imageRepository
                .findById(imageId)
                .orElseThrow(() -> new RuntimeException(String
                        .format("Image with id %s does not exist.", imageId))));
    }

    @Override
    public List<Image> loadMatchingImagesByCategoryId(Long categoryId) {
        return imageRepository.findAllByCategoryId(categoryId).stream()
                .map(imageEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Image saveImage(Image image) {
        return imageEntityMapper.toDomain(
                imageRepository.save(
                        imageEntityMapper.toEntity(image)));
    }
}
