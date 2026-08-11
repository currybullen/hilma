package com.example.demo.adapter.out.persistence;

import com.example.demo.domain.model.Book;
import org.springframework.stereotype.Component;

@Component
class BookPersistenceMapper {

    Book toDomain(BookJpaEntity entity) {
        return new Book(entity.getId(), entity.getTitle(), entity.getAuthor(), entity.getIsbn(),
                entity.getPublishedYear(), entity.getPublisher());
    }

    BookJpaEntity toEntity(Book book) {
        return new BookJpaEntity(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(),
                book.getPublishedYear(), book.getPublisher());
    }
}
