package com.example.demo.domain.port.in;

import com.example.demo.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface GetBookUseCase {

    List<Book> getAllBooks();

    Optional<Book> getBookById(Long id);

    List<Book> getBooksByAuthor(String author);

    List<Book> getBooksByTitle(String title);

    List<Book> getBooksByYear(Integer year);
}
