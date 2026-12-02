package de.landblume_glindow.website.store.adapter;

import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryOutputAdapter implements CategoryOutputPort {
    @Override
    public List<Category> loadAllCategories() {
        return List.of();
    }

    @Override
    public Category loadCategoryById(Long categoryId) {
        return null;
    }
}
