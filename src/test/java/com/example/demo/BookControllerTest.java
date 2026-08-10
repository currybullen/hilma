package com.example.demo;

import com.example.demo.dto.BookRequest;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testCreateBook() throws Exception {
        BookRequest bookRequest = new BookRequest(
            "The Great Gatsby",
            "F. Scott Fitzgerald",
            "978-0743273565",
            1925,
            "Scribner"
        );

        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"The Great Gatsby\",\"author\":\"F. Scott Fitzgerald\",\"isbn\":\"978-0743273565\",\"publishedYear\":1925,\"publisher\":\"Scribner\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("The Great Gatsby")))
                .andExpect(jsonPath("$.author", is("F. Scott Fitzgerald")));
    }

    @Test
    void testGetAllBooks() throws Exception {
        // First create a book
        Book book = new Book("Test Book", "Test Author", "123-456", 2024, "Test Publisher");
        bookRepository.save(book);

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Test Book")));
    }

    @Test
    void testGetBookById() throws Exception {
        Book book = new Book("Test Book", "Test Author", "123-456", 2024, "Test Publisher");
        Book savedBook = bookRepository.save(book);

        mockMvc.perform(get("/api/books/" + savedBook.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Test Book")));
    }

    @Test
    void testGetBooksByAuthor() throws Exception {
        Book book = new Book("Test Book", "Test Author", "123-456", 2024, "Test Publisher");
        bookRepository.save(book);

        mockMvc.perform(get("/api/books/search/author?author=Test Author"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].author", is("Test Author")));
    }

    @Test
    void testCreateBookWithValidation() throws Exception {
        // Try to create a book without required fields
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"author\":\"Only Author\"}"))
                .andExpect(status().isBadRequest());
    }
}