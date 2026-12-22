package de.landblume_glindow.website.domain.usecase;

import de.landblume_glindow.website.domain.model.AdminResponse;
import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class ImageInputAdapter implements ImageInputPort {
    private final ImageOutputPort imageOutputPort;

    @Value("${landblume.storage.image-path}")
    private String imageStoragePath;

    @Override
    public Image loadImageById(Long imageId) {
        return imageOutputPort.loadImageById(imageId);
    }

    @Override
    public List<Image> loadMatchingImagesByCategoryId(Long categoryId) {
        return imageOutputPort.loadMatchingImagesByCategoryId(categoryId);
    }

    @Override
    @Transactional
    public AdminResponse uploadImage(MultipartFile image, Long categoryId, String description) {
        if (image == null || image.isEmpty()) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Bildinhalt darf nicht leer sein.")
                    .build();
        }

        String extension = switch (Objects.toString(image.getContentType(), "")) {
            case "image/png" -> ".png";
            case "image/jpeg" -> ".jpg";
            case "image/webp" -> ".webp";
            default -> null;
        };
        if (extension == null) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Bildformat " + image.getContentType() + " wird nicht unterstützt.")
                    .build();
        }

        String filename = UUID.randomUUID() + extension;
        Path directory = Path.of(imageStoragePath).toAbsolutePath().normalize();
        Path filePath = directory.resolve(filename);

        try {
            Files.createDirectories(directory);
            image.transferTo(filePath);
        } catch (IOException e) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Bild konnte nicht gespeichert werden.")
                    .build();
        }

        imageOutputPort.saveImage(Image.builder()
                .filename(filename)
                .description(description)
                .datum(LocalDate.now())
                .categoryId(categoryId)
                .build());

        return AdminResponse.builder()
                .success(true)
                .message("Bild wurde erfolgreich gespeichert.")
                .build();
    }
}
