package com.example.demo.domain.port.out;

import com.example.demo.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepositoryPort {

    Book save(Book book);

    List<Book> findAll();

    Optional<Book> findById(Long id);

    List<Book> findByAuthor(String author);

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByPublishedYear(Integer year);

    void deleteById(Long id);
}
