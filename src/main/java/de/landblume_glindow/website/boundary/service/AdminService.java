package de.landblume_glindow.website.boundary.service;

import de.landblume_glindow.website.boundary.dto.AdminResponseDto;
import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.mapper.AdminResponseDtoMapper;
import de.landblume_glindow.website.boundary.mapper.CategoryDtoMapper;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.input.VacationInputPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class AdminService {
    private final CategoryInputPort categoryInputPort;
    private final ImageInputPort imageInputPort;
    private final VacationInputPort vacationInputPort;
    private final CategoryDtoMapper categoryDtoMapper;
    private final AdminResponseDtoMapper adminResponseDtoMapper;

    public List<CategoryDto> loadCategories() {
        return categoryInputPort.loadAllCategories().stream().map(categoryDtoMapper::toDto).toList();
    }

    public AdminResponseDto saveCategory(String name) {
        return adminResponseDtoMapper.toDto(categoryInputPort.saveCategory(name));
    }

    public AdminResponseDto uploadImage(MultipartFile image, Long categoryId, String description) {
        return adminResponseDtoMapper.toDto(imageInputPort.uploadImage(image, categoryId, description));
    }

    public AdminResponseDto saveDefaultVacation(LocalDate from, LocalDate until) {
        return adminResponseDtoMapper.toDto(vacationInputPort.saveDefaultVacation(from, until));
    }
}
