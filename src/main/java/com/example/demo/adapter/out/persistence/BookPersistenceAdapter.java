package com.example.demo.adapter.out.persistence;

import com.example.demo.domain.model.Book;
import com.example.demo.domain.port.out.BookRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class BookPersistenceAdapter implements BookRepositoryPort {

    private final SpringDataBookRepository springDataBookRepository;
    private final BookPersistenceMapper mapper;

    public BookPersistenceAdapter(SpringDataBookRepository springDataBookRepository, BookPersistenceMapper mapper) {
        this.springDataBookRepository = springDataBookRepository;
        this.mapper = mapper;
    }

    @Override
    public Book save(Book book) {
        BookJpaEntity saved = springDataBookRepository.save(mapper.toEntity(book));
        return mapper.toDomain(saved);
    }

    @Override
    public List<Book> findAll() {
        return springDataBookRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Book> findById(Long id) {
        return springDataBookRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return springDataBookRepository.findByAuthor(author).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByTitleContainingIgnoreCase(String title) {
        return springDataBookRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByPublishedYear(Integer year) {
        return springDataBookRepository.findByPublishedYear(year).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        springDataBookRepository.deleteById(id);
    }
}
