package de.landblume_glindow.website.store.adapter;

import de.landblume_glindow.website.domain.model.Category;
import de.landblume_glindow.website.domain.model.Image;
import de.landblume_glindow.website.domain.port.output.CategoryOutputPort;
import de.landblume_glindow.website.store.mapper.CategoryEntityMapper;
import de.landblume_glindow.website.store.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryOutputAdapter implements CategoryOutputPort {
    private final CategoryRepository categoryRepository;
    private final CategoryEntityMapper categoryEntityMapper;

    @Override
    public List<Category> loadAllCategories() {
        return categoryRepository.findAllByOrderByNameAsc().stream().map(categoryEntityMapper::toDomain).toList();
    }

    @Override
    public Category loadCategoryById(Long categoryId) {
        return categoryEntityMapper.toDomain(categoryRepository
                .findById(categoryId)
                .orElseThrow(() -> new RuntimeException(String
                        .format("Category with id %s does not exist.", categoryId))));
    }

    @Override
    public void saveCategory(Category category) {
        categoryRepository.save(
                        categoryEntityMapper.toEntity(category));
    }
}
