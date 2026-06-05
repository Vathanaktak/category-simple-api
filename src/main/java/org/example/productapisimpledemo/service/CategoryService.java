package org.example.productapisimpledemo.service;

import org.example.productapisimpledemo.dto.CategoryRequest;
import org.example.productapisimpledemo.dto.CategoryResponse;
import org.example.productapisimpledemo.dto.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategory();
    CategoryResponse createCategory(CategoryRequest categoryRequest);
    CategoryResponse updateCategory(UpdateCategoryRequest updateCategoryRequest, Integer id);
    boolean deleteCategory(Integer id);
    CategoryResponse findCategoryById(Integer id);
}
