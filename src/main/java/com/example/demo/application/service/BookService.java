package com.example.demo.application.service;

import com.example.demo.domain.model.Book;
import com.example.demo.domain.port.in.CreateBookCommand;
import com.example.demo.domain.port.in.CreateBookUseCase;
import com.example.demo.domain.port.in.DeleteBookUseCase;
import com.example.demo.domain.port.in.GetBookUseCase;
import com.example.demo.domain.port.out.BookRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService implements CreateBookUseCase, GetBookUseCase, DeleteBookUseCase {

    private final BookRepositoryPort bookRepositoryPort;

    public BookService(BookRepositoryPort bookRepositoryPort) {
        this.bookRepositoryPort = bookRepositoryPort;
    }

    @Override
    public Book createBook(CreateBookCommand command) {
        Book book = Book.create(command.title(), command.author(), command.isbn(),
                command.publishedYear(), command.publisher());
        return bookRepositoryPort.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepositoryPort.findAll();
    }

    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepositoryPort.findById(id);
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        return bookRepositoryPort.findByAuthor(author);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepositoryPort.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Book> getBooksByYear(Integer year) {
        return bookRepositoryPort.findByPublishedYear(year);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepositoryPort.deleteById(id);
    }
}
