package org.example.excperement_spring.dto;

import jakarta.validation.constraints.NotNull;

public record BookDto(
        @NotNull(message = "Title must not be null")
        String title,
        @NotNull(message = "Author must not be null")
        String author
) {
}
