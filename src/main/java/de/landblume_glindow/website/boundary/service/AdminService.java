package de.landblume_glindow.website.boundary.service;

import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.mapper.CategoryDtoMapper;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@AllArgsConstructor
public class AdminService {
    private final CategoryInputPort categoryInputPort;
    private final ImageInputPort imageInputPort;
    private final CategoryDtoMapper categoryDtoMapper;

    public List<CategoryDto> loadCategories() {
        return categoryInputPort.loadAllCategories().stream().map(categoryDtoMapper::toDto).toList();
    }

    public void saveCategory(String name) {
        categoryInputPort.saveCategory(name);
    }

    public void uploadImage(MultipartFile image, Long categoryId, String description) {
        imageInputPort.uploadImage(image, categoryId, description);
    }
}
