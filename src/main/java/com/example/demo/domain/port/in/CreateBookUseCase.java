package com.example.demo.domain.port.in;

import com.example.demo.domain.model.Book;

public interface CreateBookUseCase {

    Book createBook(CreateBookCommand command);
}
