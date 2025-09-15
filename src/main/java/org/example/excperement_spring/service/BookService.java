package org.example.excperement_spring.service;

import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.BookDto;
import org.example.excperement_spring.entity.Author;
import org.example.excperement_spring.entity.Book;
import org.example.excperement_spring.mapper.BookMapper;
import org.example.excperement_spring.repository.AuthorRepository;
import org.example.excperement_spring.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;


    public BookDto save(BookDto bookDto) {
        Author author = authorRepository.findByName(bookDto.author());
        Book book = bookMapper.bookDtoToBook(bookDto, author);

        return bookMapper.bookToBookDto(bookRepository.save(book));
    }

    public List<BookDto> getAll() {
        return bookMapper.bookListToBookDtoList(bookRepository.findAll());
    }
}
