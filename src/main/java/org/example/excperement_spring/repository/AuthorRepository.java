package org.example.excperement_spring.repository;

import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.BaseAuthorDto;
import org.example.excperement_spring.entity.Author;
import org.example.excperement_spring.exception.AuthorNotFound;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthorRepository {
    private final AuthorCrudRepository authorCrudRepository;

    public Author save(Author author) {
        return authorCrudRepository.save(author);
    }

    public List<Author> findAll() {
        return new ArrayList<>(authorCrudRepository.findAll());
    }

    public Author findByName(String name) {
        return authorCrudRepository.findByName(name).orElseThrow(() -> new AuthorNotFound("Author not found"));
    }


    public void deleteById(Integer id) {
        authorCrudRepository.deleteById(id);
    }
}
