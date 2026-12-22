package de.landblume_glindow.website.domain.port.input;

import de.landblume_glindow.website.domain.model.AdminResponse;
import de.landblume_glindow.website.domain.model.Category;

import java.util.List;

public interface CategoryInputPort {
    List<Category> loadAllCategories();

    Category loadCategoryById(Long categoryId);

    AdminResponse saveCategory(String name);
}
