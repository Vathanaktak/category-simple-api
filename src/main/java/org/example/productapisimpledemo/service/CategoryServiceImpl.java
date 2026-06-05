package org.example.productapisimpledemo.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.productapisimpledemo.dto.CategoryRequest;
import org.example.productapisimpledemo.dto.CategoryResponse;
import org.example.productapisimpledemo.dto.UpdateCategoryRequest;
import org.example.productapisimpledemo.entity.Category;
import org.example.productapisimpledemo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService{
    private final CategoryRepository categoryRepository;
    static Integer nextId = 4;
    public CategoryResponse mapToCategoryResponse(Category category){
        return new CategoryResponse(
                category.getId(), category.getName(),
                category.getDescription(), category.isActive()
        );
    }
    public Category mapToCategory(
            CategoryRequest categoryRequest){
        Category category = new Category();
        category.setActive(categoryRequest.isActive());
        category.setDescription(categoryRequest.description());
        category.setName(categoryRequest.name());
        return category;
    }

    @Override
    public List<CategoryResponse> getAllCategory() {
        return categoryRepository.getAllCategory()
                .stream()
                .map(this::mapToCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse createCategory(
            CategoryRequest categoryRequest) {
        var category = mapToCategory(categoryRequest);
        category.setId(nextId++);
        return mapToCategoryResponse(
                categoryRepository.createCategory(category));
    }

    @Override
    public CategoryResponse updateCategory(
            UpdateCategoryRequest updateCategoryRequest,
            Integer id) {
        var existingCategory = categoryRepository.findCategoryById(id);
        if(existingCategory == null){
            log.info("Category with id{} not found ",id);
            return null;
        }
        existingCategory.setActive(updateCategoryRequest.isActive());
        if(updateCategoryRequest.description() != null){
            existingCategory.setDescription(updateCategoryRequest.description());
        }
        if(updateCategoryRequest.name() != null){
            existingCategory.setName(updateCategoryRequest.name());
        }
        categoryRepository.updateCategory(existingCategory);
        return mapToCategoryResponse(existingCategory);
    }

    @Override
    public boolean deleteCategory(Integer id) {
        var category = categoryRepository.delete(id);
        if(!category){
            log.info("Delete category fails because category not found");
            return false;
        }
        return true;
    }

    @Override
    public CategoryResponse findCategoryById(Integer id) {
        var category = categoryRepository.findCategoryById(id);
        if(category == null){
            log.info("Category not found");
            return null;
        }
        return mapToCategoryResponse(category);
    }
}
