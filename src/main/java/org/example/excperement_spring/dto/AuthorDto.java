package org.example.excperement_spring.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AuthorDto(@NotNull(message = "Name must not be null")
                        String name,
                        List<BookDto> books) implements BaseAuthorDto{
    @Override
    public String getName() {
        return name;
    }
}
