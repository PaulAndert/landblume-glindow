package de.landblume_glindow.website.domain.usecase;

import de.landblume_glindow.website.domain.model.AdminResponse;
import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.port.input.CategoryInputPort;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class CategoryInputAdapter implements CategoryInputPort {
    private final CategoryOutputPort categoryOutputPort;

    @Override
    public List<Category> loadAllCategories() {
        return categoryOutputPort.loadAllCategories();
    }

    @Override
    public Category loadCategoryById(Long categoryId) {
        return categoryOutputPort.loadCategoryById(categoryId);
    }

    @Override
    public AdminResponse saveCategory(String name) {
        categoryOutputPort.saveCategory(Category.builder().name(name).build());
        return AdminResponse.builder()
                .success(true)
                .message("Kategorie wurde erfolgreich gespeichert.")
                .build();
    }
}
