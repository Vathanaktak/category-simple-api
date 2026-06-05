package org.example.productapisimpledemo.restController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.productapisimpledemo.dto.CategoryRequest;
import org.example.productapisimpledemo.dto.CategoryResponse;
import org.example.productapisimpledemo.dto.UpdateCategoryRequest;
import org.example.productapisimpledemo.service.CategoryServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@AllArgsConstructor
public class CategoryRestController {
    private final CategoryServiceImpl categoryService;

    @GetMapping
    public List<CategoryResponse> getAllCategory(){
        return categoryService.getAllCategory();
    }

    @PostMapping
    public CategoryResponse createCategory(
            @Valid @RequestBody CategoryRequest categoryRequest){
        return categoryService.createCategory(categoryRequest);
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(
            @PathVariable Integer id){
        return categoryService.findCategoryById(id);
    }
    @PatchMapping("/{id}")
    public CategoryResponse updateCategory(
            @RequestBody UpdateCategoryRequest updateCategoryRequest,
            @PathVariable Integer id){
        return categoryService.updateCategory(
                updateCategoryRequest,
                id);
    }
    @DeleteMapping("/{id}")
    public Boolean DeleteCategory(@PathVariable Integer id){
        return categoryService.deleteCategory(id);
    }
}
