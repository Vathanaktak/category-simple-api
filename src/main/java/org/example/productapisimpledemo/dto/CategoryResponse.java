package org.example.productapisimpledemo.dto;

public record CategoryResponse(
        Integer id,
        String name,
        String description,
        boolean isActive
) {
}
