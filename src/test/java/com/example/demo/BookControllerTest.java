package com.example.demo;

import com.example.demo.controller.BookController;
import com.example.demo.dto.BookRequest;
import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

public class BookControllerTest {

    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController bookController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateBook() {
        BookRequest request = new BookRequest(
            "The Great Gatsby",
            "F. Scott Fitzgerald",
            "978-0743273565",
            1925,
            "Scribner"
        );

        Book savedBook = new Book(
            "The Great Gatsby",
            "F. Scott Fitzgerald",
            "978-0743273565",
            1925,
            "Scribner"
        );
        savedBook.setId(1L);

        when(bookService.saveBook(any(BookRequest.class))).thenReturn(savedBook);

        var response = bookController.createBook(request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals("The Great Gatsby", response.getBody().getTitle());
        assertEquals("F. Scott Fitzgerald", response.getBody().getAuthor());
        verify(bookService, times(1)).saveBook(any(BookRequest.class));
    }

    @Test
    void testGetAllBooks() {
        Book book1 = new Book("Book 1", "Author 1", "123", 2024, "Pub 1");
        book1.setId(1L);
        Book book2 = new Book("Book 2", "Author 2", "456", 2023, "Pub 2");
        book2.setId(2L);

        when(bookService.getAllBooks()).thenReturn(Arrays.asList(book1, book2));

        var response = bookController.getAllBooks();

        assertEquals(200, response.getStatusCode().value());
        List<Book> books = response.getBody();
        assertNotNull(books);
        assertEquals(2, books.size());
        verify(bookService, times(1)).getAllBooks();
    }

    @Test
    void testGetBookById() {
        Book book = new Book("Test Book", "Test Author", "123", 2024, "Test Pub");
        book.setId(1L);

        when(bookService.getBookById(1L)).thenReturn(Optional.of(book));

        var response = bookController.getBookById(1L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Test Book", response.getBody().getTitle());
        verify(bookService, times(1)).getBookById(1L);
    }

    @Test
    void testGetBookByIdNotFound() {
        when(bookService.getBookById(999L)).thenReturn(Optional.empty());

        var response = bookController.getBookById(999L);

        assertEquals(404, response.getStatusCode().value());
        verify(bookService, times(1)).getBookById(999L);
    }

    @Test
    void testGetBooksByAuthor() {
        Book book = new Book("Test Book", "Test Author", "123", 2024, "Test Pub");
        book.setId(1L);

        when(bookService.getBooksByAuthor("Test Author")).thenReturn(Arrays.asList(book));

        var response = bookController.getBooksByAuthor("Test Author");

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
        verify(bookService, times(1)).getBooksByAuthor("Test Author");
    }

    @Test
    void testDeleteBook() {
        doNothing().when(bookService).deleteBook(1L);

        var response = bookController.deleteBook(1L);

        assertEquals(204, response.getStatusCode().value());
        verify(bookService, times(1)).deleteBook(1L);
    }
}
