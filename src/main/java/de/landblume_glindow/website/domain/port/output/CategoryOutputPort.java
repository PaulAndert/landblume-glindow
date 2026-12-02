package de.landblume_glindow.website.domain.port.output;

import de.landblume_glindow.website.domain.model.Category;

import java.util.List;

public interface CategoryOutputPort {
    List<Category> loadAllCategories();

    Category loadCategoryById(Long categoryId);

    void saveCategory(Category category);
}
