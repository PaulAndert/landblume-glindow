package de.landblume_glindow.website.boundary.service;

import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.dto.ImageDto;
import de.landblume_glindow.website.boundary.dto.TimeDto;
import de.landblume_glindow.website.boundary.dto.VacationDto;
import de.landblume_glindow.website.boundary.mapper.CategoryDtoMapper;
import de.landblume_glindow.website.boundary.mapper.ImageDtoMapper;
import de.landblume_glindow.website.boundary.mapper.TimeDtoMapper;
import de.landblume_glindow.website.boundary.mapper.VacationDtoMapper;
import de.landblume_glindow.website.domain.port.input.HomepageInputPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class HomepageService {
    private final HomepageInputPort homepageInputPort;
    private final CategoryDtoMapper categoryDtoMapper;
    private final ImageDtoMapper imageDtoMapper;
    private final TimeDtoMapper timeDtoMapper;
    private final VacationDtoMapper vacationDtoMapper;

    public List<CategoryDto> loadAllCategories() {
        return homepageInputPort.loadAllCategories().stream()
                .map(categoryDtoMapper::toDto).toList();
    }

    public CategoryDto loadCategoryById(Long categoryId) {
        return categoryDtoMapper.toDto(homepageInputPort.loadCategoryById(categoryId));
    }

    public ImageDto loadImageById(Long imageId) {
        return imageDtoMapper.toDto(homepageInputPort.loadImageById(imageId));
    }

    public List<ImageDto> loadMatchingImagesByCategoryId(Long categoryId) {
        return homepageInputPort.loadMatchingImagesByCategoryId(categoryId).stream()
                .map(imageDtoMapper::toDto).toList();
    }

    public List<TimeDto> loadMatchingTimes() {
        return homepageInputPort.loadMatchingTimes().stream()
                .map(timeDtoMapper::toDto).toList();
    }

    public List<VacationDto> loadMatchingVacations() {
        return homepageInputPort.loadMatchingVacations().stream()
                .map(vacationDtoMapper::toDto).toList();
    }
}
