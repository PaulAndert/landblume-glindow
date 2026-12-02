package de.landblume_glindow.website.boundary.service;

import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.dto.ImageDto;
import de.landblume_glindow.website.boundary.dto.TimeDto;
import de.landblume_glindow.website.boundary.dto.VacationDto;
import de.landblume_glindow.website.boundary.mapper.CategoryDtoMapper;
import de.landblume_glindow.website.boundary.mapper.ImageDtoMapper;
import de.landblume_glindow.website.boundary.mapper.TimeDtoMapper;
import de.landblume_glindow.website.boundary.mapper.VacationDtoMapper;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.input.ImageInputPort;
import de.landblume_glindow.website.domain.port.input.TimeInputPort;
import de.landblume_glindow.website.domain.port.input.VacationInputPort;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HomepageService {
    private final CategoryInputPort categoryInputPort;
    private final ImageInputPort imageInputPort;
    private final TimeInputPort timeInputPort;
    private final VacationInputPort vacationInputPort;
    private final CategoryDtoMapper categoryDtoMapper;
    private final ImageDtoMapper imageDtoMapper;
    private final TimeDtoMapper timeDtoMapper;
    private final VacationDtoMapper vacationDtoMapper;

    public List<CategoryDto> loadAllCategories() {
        return categoryInputPort.loadAllCategories().stream()
                .map(categoryDtoMapper::toDto).toList();
    }

    public CategoryDto loadCategoryById(Long categoryId) {
        return categoryDtoMapper.toDto(categoryInputPort.loadCategoryById(categoryId));
    }

    public ImageDto loadImageById(Long imageId) {
        return imageDtoMapper.toDto(imageInputPort.loadImageById(imageId));
    }

    public List<ImageDto> loadMatchingImagesByCategoryId(Long categoryId) {
        return imageInputPort.loadMatchingImagesByCategoryId(categoryId).stream()
                .map(imageDtoMapper::toDto).toList();
    }

    public List<TimeDto> loadMatchingTimes() {
        return timeInputPort.loadMatchingTimes().stream()
                .map(timeDtoMapper::toDto).toList();
    }

    public List<VacationDto> loadMatchingVacations() {
        return vacationInputPort.loadMatchingVacations().stream()
                .map(vacationDtoMapper::toDto).toList();
    }
}
