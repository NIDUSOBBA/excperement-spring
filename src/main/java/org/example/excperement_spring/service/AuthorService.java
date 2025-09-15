package org.example.excperement_spring.service;

import lombok.RequiredArgsConstructor;
import org.example.excperement_spring.dto.AuthorDto;
import org.example.excperement_spring.dto.BaseAuthorDto;
import org.example.excperement_spring.mapper.AuthorMapper;
import org.example.excperement_spring.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public BaseAuthorDto save (AuthorDto authorDto) {
        return authorMapper.authorToDto(authorRepository.save(authorMapper.dtoToAuthor(authorDto)));
    }

    public List<BaseAuthorDto> getAll() {

        return authorMapper.authorListToDtoList(authorRepository.findAll());
    }

    public void delete(Integer id) {
        authorRepository.deleteById(id);
    }
}
