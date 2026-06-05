package org.example.productapisimpledemo.dto;

public record UpdateCategoryRequest(
        String name,
        String description,
        boolean isActive
) {
}
