package org.example.excperement_spring.repository;

import org.example.excperement_spring.entity.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookCrudRepository extends CrudRepository<Book, Integer> {

}
