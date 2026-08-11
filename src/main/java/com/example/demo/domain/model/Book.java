package com.example.demo.domain.model;

public class Book {

    private final Long id;
    private final String title;
    private final String author;
    private final String isbn;
    private final Integer publishedYear;
    private final String publisher;

    public Book(Long id, String title, String author, String isbn, Integer publishedYear, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.publisher = publisher;
    }

    public static Book create(String title, String author, String isbn, Integer publishedYear, String publisher) {
        return new Book(null, title, author, isbn, publishedYear, publisher);
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public String getPublisher() {
        return publisher;
    }
}
