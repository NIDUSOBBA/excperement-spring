package org.example.excperement_spring.mapper;

import org.example.excperement_spring.dto.BookDto;
import org.example.excperement_spring.entity.Author;
import org.example.excperement_spring.entity.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {

    public Book bookDtoToBook(BookDto bookDto, Author author) {
        return new Book(bookDto.title(), author);
    }

    public BookDto bookToBookDto(Book book) {
        return new BookDto(book.getTitle(),book.getAuthor().getName());
    }

    public List<BookDto> bookListToBookDtoList(List<Book> bookList) {
        List<BookDto> bookDtoList = new ArrayList<>();
        for (Book book : bookList) {
            bookDtoList.add(bookToBookDto(book));
        }
        return bookDtoList;
    }
}
