package com.example.demo.adapter.in.web;

import com.example.demo.adapter.in.web.dto.BookRequest;
import com.example.demo.adapter.in.web.dto.BookResponse;
import com.example.demo.domain.model.Book;
import com.example.demo.domain.port.in.CreateBookUseCase;
import com.example.demo.domain.port.in.DeleteBookUseCase;
import com.example.demo.domain.port.in.GetBookUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final CreateBookUseCase createBookUseCase;
    private final GetBookUseCase getBookUseCase;
    private final DeleteBookUseCase deleteBookUseCase;
    private final BookWebMapper mapper;

    public BookController(CreateBookUseCase createBookUseCase, GetBookUseCase getBookUseCase,
                           DeleteBookUseCase deleteBookUseCase, BookWebMapper mapper) {
        this.createBookUseCase = createBookUseCase;
        this.getBookUseCase = getBookUseCase;
        this.deleteBookUseCase = deleteBookUseCase;
        this.mapper = mapper;
    }

    /**
     * Save a new book
     * POST /api/books
     */
    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest bookRequest) {
        Book savedBook = createBookUseCase.createBook(mapper.toCommand(bookRequest));
        return new ResponseEntity<>(mapper.toResponse(savedBook), HttpStatus.CREATED);
    }

    /**
     * Get all books
     * GET /api/books
     */
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        List<BookResponse> books = getBookUseCase.getAllBooks().stream()
                .map(mapper::toResponse)
                .toList();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /**
     * Get book by ID
     * GET /api/books/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        return getBookUseCase.getBookById(id)
                .map(mapper::toResponse)
                .map(book -> new ResponseEntity<>(book, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Get books by author
     * GET /api/books/search/author?author=...
     */
    @GetMapping("/search/author")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(@RequestParam String author) {
        List<BookResponse> books = getBookUseCase.getBooksByAuthor(author).stream()
                .map(mapper::toResponse)
                .toList();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /**
     * Get books by title (partial match)
     * GET /api/books/search/title?title=...
     */
    @GetMapping("/search/title")
    public ResponseEntity<List<BookResponse>> getBooksByTitle(@RequestParam String title) {
        List<BookResponse> books = getBookUseCase.getBooksByTitle(title).stream()
                .map(mapper::toResponse)
                .toList();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /**
     * Get books by publication year
     * GET /api/books/search/year?year=...
     */
    @GetMapping("/search/year")
    public ResponseEntity<List<BookResponse>> getBooksByYear(@RequestParam Integer year) {
        List<BookResponse> books = getBookUseCase.getBooksByYear(year).stream()
                .map(mapper::toResponse)
                .toList();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /**
     * Delete a book by ID
     * DELETE /api/books/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        deleteBookUseCase.deleteBook(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
