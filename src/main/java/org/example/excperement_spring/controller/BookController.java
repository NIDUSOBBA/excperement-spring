package org.example.excperement_spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.BookDto;
import org.example.excperement_spring.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("library/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/newBook")
    public ResponseEntity<BookDto> newBook(@RequestBody @Valid BookDto bookDto) {
        return ResponseEntity.ok().body(bookService.save(bookDto));
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        return ResponseEntity.ok().body(bookService.getAll());
    }

}
