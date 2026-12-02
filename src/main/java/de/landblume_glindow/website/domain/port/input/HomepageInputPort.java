package de.landblume_glindow.website.domain.port.input;

import java.util.List;

import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.dto.ImageDto;
import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.domain.model.Vacation;

public interface HomepageInputPort {
    List<Category> loadAllCategories();

    Category loadCategoryById(Long categoryId);

    Image loadImageById(Long imageId);

    List<Image> loadMatchingImagesByCategoryId(Long categoryId);

    List<Time> loadMatchingTimes();

    List<Vacation> loadMatchingVacations();
}
