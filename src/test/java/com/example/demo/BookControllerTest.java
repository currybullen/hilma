package com.example.demo;

import com.example.demo.domain.model.Book;
import com.example.demo.domain.port.out.BookRepositoryPort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepositoryPort bookRepositoryPort;

    @Test
    void testCreateBook() throws Exception {
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"The Great Gatsby\",\"author\":\"F. Scott Fitzgerald\",\"isbn\":\"978-0743273565\",\"publishedYear\":1925,\"publisher\":\"Scribner\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("The Great Gatsby")))
                .andExpect(jsonPath("$.author", is("F. Scott Fitzgerald")));
    }

    @Test
    void testGetAllBooks() throws Exception {
        bookRepositoryPort.save(Book.create("Test Book", "Test Author", "123-456", 2024, "Test Publisher"));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Test Book")));
    }

    @Test
    void testGetBookById() throws Exception {
        Book savedBook = bookRepositoryPort.save(Book.create("Test Book", "Test Author", "123-456", 2024, "Test Publisher"));

        mockMvc.perform(get("/api/books/" + savedBook.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Test Book")));
    }

    @Test
    void testGetBooksByAuthor() throws Exception {
        bookRepositoryPort.save(Book.create("Test Book", "Test Author", "123-456", 2024, "Test Publisher"));

        mockMvc.perform(get("/api/books/search/author?author=Test Author"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].author", is("Test Author")));
    }

    @Test
    void testCreateBookWithValidation() throws Exception {
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"author\":\"Only Author\"}"))
                .andExpect(status().isBadRequest());
    }
}
