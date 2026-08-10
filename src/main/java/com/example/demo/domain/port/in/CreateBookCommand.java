package com.example.demo.domain.port.in;

public record CreateBookCommand(String title, String author, String isbn, Integer publishedYear, String publisher) {
}
