package org.example.productapisimpledemo.advisor;

import org.example.productapisimpledemo.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class RestControllerAdvisor {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodNotValidException(
            MethodArgumentNotValidException exception
    ) {
        Map<String, String> errors = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(
                error ->
                        errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ResponseEntity<>(
                ErrorResponse.builder()
                        .message("data is invalid")
                        .localDate(LocalDateTime.now())
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .error(errors)
                        .build(),
                HttpStatus.BAD_REQUEST
        );
    }
    //for not found product
    //NoSuchElement Exception
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse<?>> handleNoSuchElement(
            NoSuchElementException exception
    ){
        return new ResponseEntity<>(
                ErrorResponse.builder()
                        .message("Not Found")
                        .localDate(LocalDateTime.now())
                        .statusCode(HttpStatus.NOT_FOUND.value())
                        .error(exception.getMessage())
                        .build(),
                HttpStatus.NOT_FOUND
        );
    }
}
