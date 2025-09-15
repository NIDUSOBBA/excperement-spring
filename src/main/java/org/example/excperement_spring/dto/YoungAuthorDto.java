package org.example.excperement_spring.dto;

public record YoungAuthorDto(String name) implements BaseAuthorDto {
    @Override
    public String getName() {
        return name;
    }
}
