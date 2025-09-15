package org.example.excperement_spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.AuthorDto;
import org.example.excperement_spring.dto.BaseAuthorDto;
import org.example.excperement_spring.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("library/author")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @PostMapping("/newAuthor")
    public ResponseEntity<BaseAuthorDto> addAuthor(@RequestBody @Valid AuthorDto authorDto) {
        return ResponseEntity.ok().body(authorService.save(authorDto));
    }

    @GetMapping
    public ResponseEntity<List<BaseAuthorDto>> getAllAuthors() {
        return ResponseEntity.ok().body(authorService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable String id) {
        authorService.delete(Integer.parseInt(id));
        return ResponseEntity.ok().body("Deleted author with id " + id);
    }


}
