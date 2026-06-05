package org.example.productapisimpledemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryRequest(
        //NotBlank use for Text
        @NotBlank(message = "Category must have name")
        String name,
        @NotBlank(message = "description is required")
        String description,
        //NotNull use for number
        @NotNull(message = "isActive is required")
        Boolean isActive
) {

}
