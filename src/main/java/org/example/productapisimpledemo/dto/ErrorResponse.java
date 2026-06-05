package org.example.productapisimpledemo.dto;

import lombok.Builder;

import java.time.LocalDateTime;

//use to throw error to client
@Builder
public record ErrorResponse<T>(
        LocalDateTime localDate,
        String message,
        T error,
        Integer statusCode
) {
}
