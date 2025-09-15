package org.example.excperement_spring.repository;

import org.example.excperement_spring.entity.Author;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorCrudRepository extends JpaRepository<Author, Integer> {

    Optional<Author> findByName(String name);

    @EntityGraph(attributePaths = {"books"})
    List<Author> findAll();
}
