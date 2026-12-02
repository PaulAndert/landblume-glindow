package de.landblume_glindow.website.domain.usecase;

import java.util.List;

import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.domain.model.Vacation;
import de.landblume_glindow.website.domain.port.input.HomepageInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.domain.port.output.ImageOutputPort;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class HomepageInputAdapter implements HomepageInputPort {
    private final CategoryOutputPort categoryOutputPort;
    private final ImageOutputPort imageOutputPort;
    private final TimeOutputPort timeOutputPort;
    private final VacationOutputPort vacationOutputPort;

    @Override
    public List<Category> loadAllCategories() {
        return categoryOutputPort.loadAllCategories();
    }

    @Override
    public Category loadCategoryById(Long categoryId) {
        return categoryOutputPort.loadCategoryById(categoryId);
    }

    @Override
    public Image loadImageById(Long imageId) {
        return imageOutputPort.loadImageById(imageId);
    }

    @Override
    public List<Image> loadMatchingImagesByCategoryId(Long categoryId) {
        return imageOutputPort.loadMatchingImagesByCategoryId(categoryId);
    }

    @Override
    public List<Time> loadMatchingTimes() {
        return timeOutputPort.loadMatchingTimes();
    }

    @Override
    public List<Vacation> loadMatchingVacations() {
        return vacationOutputPort.loadMatchingVacations();
    }
}
