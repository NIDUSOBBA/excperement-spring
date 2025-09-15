package org.example.excperement_spring.repository;

import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.entity.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
public class BookRepository {
    private final BookCrudRepository bookCrudRepository;

    public Book save(Book book) {
        return bookCrudRepository.save(book);
    }

    public List<Book> findAll() {
        return StreamSupport.stream(
                bookCrudRepository.findAll().spliterator(),false)
                .collect(Collectors.toList());
    }
}
