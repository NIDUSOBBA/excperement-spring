package org.example.excperement_spring.mapper;

import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.AuthorDto;
import org.example.excperement_spring.dto.BaseAuthorDto;
import org.example.excperement_spring.dto.YoungAuthorDto;
import org.example.excperement_spring.entity.Author;
import org.example.excperement_spring.repository.AuthorRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthorMapper {
    private final BookMapper bookMapper;

    public Author dtoToAuthor(AuthorDto authorDto) {
        return new Author(authorDto.name());
    }

    public BaseAuthorDto authorToDto(Author author) {
        if (author.getBooks() != null) {
            return new AuthorDto(author.getName(),bookMapper.bookListToBookDtoList(author.getBooks()));
        }else {
            return new YoungAuthorDto(author.getName());
        }
    }

    public List<BaseAuthorDto> authorListToDtoList(List<Author> authorList) {
        List<BaseAuthorDto> authorDtoList = new ArrayList<>();
        for (Author author : authorList) {
            authorDtoList.add(authorToDto(author));
        }
        return authorDtoList;
    }
}
