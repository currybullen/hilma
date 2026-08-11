package com.example.demo.adapter.in.web;

import com.example.demo.adapter.in.web.dto.BookRequest;
import com.example.demo.adapter.in.web.dto.BookResponse;
import com.example.demo.domain.model.Book;
import com.example.demo.domain.port.in.CreateBookCommand;
import org.springframework.stereotype.Component;

@Component
class BookWebMapper {

    CreateBookCommand toCommand(BookRequest request) {
        return new CreateBookCommand(request.getTitle(), request.getAuthor(), request.getIsbn(),
                request.getPublishedYear(), request.getPublisher());
    }

    BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(),
                book.getPublishedYear(), book.getPublisher());
    }
}
