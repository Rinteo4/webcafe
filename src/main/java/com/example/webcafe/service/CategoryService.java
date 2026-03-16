package com.example.webcafe.service;
import java.util.List;
import com.example.webcafe.entity.Category;
import com.example.webcafe.repository.CategoryRepository;

public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }
    public Category updateCategory(Long id, Category categoryDetails) {
        Category existing = categoryRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(categoryDetails.getName());
            return categoryRepository.save(existing);
        }
        return null;
    }
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
