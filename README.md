# Hilma - Book Management API

A Spring Boot application for managing book information with a RESTful API and database storage.

## Features

- Create, read, update, and delete books
- Search books by author, title, or publication year
- Input validation for book data
- In-memory H2 database for development and testing
- RESTful API design

## API Endpoints

### Create a Book
**POST** `/api/books`

Creates a new book with the provided information.

**Request Body:**
```json
{
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald",
  "isbn": "978-0743273565",
  "publishedYear": 1925,
  "publisher": "Scribner"
}
```

**Response:** `201 Created` with the saved book object

### Get All Books
**GET** `/api/books`

Retrieves all books from the database.

**Response:** `200 OK` with a list of books

### Get Book by ID
**GET** `/api/books/{id}`

Retrieves a specific book by its ID.

**Response:** `200 OK` with the book object, or `404 Not Found`

### Search Books by Author
**GET** `/api/books/search/author?author={author}`

Searches for books by author name (exact match).

**Response:** `200 OK` with a list of matching books

### Search Books by Title
**GET** `/api/books/search/title?title={title}`

Searches for books by title (partial match, case-insensitive).

**Response:** `200 OK` with a list of matching books

### Search Books by Year
**GET** `/api/books/search/year?year={year}`

Retrieves books published in a specific year.

**Response:** `200 OK` with a list of books

### Delete a Book
**DELETE** `/api/books/{id}`

Deletes a book by its ID.

**Response:** `204 No Content`

## Running the Application

### Prerequisites
- Java 26 or higher
- Gradle 8.x or higher

### Build and Run
```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`.

### Access H2 Console
The H2 database console is available at `http://localhost:8080/h2-console` with the following credentials:
- JDBC URL: `jdbc:h2:mem:bookdb`
- Username: `sa`
- Password: (empty)

## Testing

Run all tests:
```bash
./gradlew test
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── DemoApplication.java      # Main application class
│   │   ├── controller/
│   │   │   └── BookController.java   # REST API endpoints
│   │   ├── dto/
│   │   │   └── BookRequest.java      # Request DTO
│   │   ├── model/
│   │   │   └── Book.java             # JPA Entity
│   │   ├── repository/
│   │   │   └── BookRepository.java   # Data access layer
│   │   └── service/
│   │       └── BookService.java      # Business logic
│   └── resources/
│       └── application.yaml          # Configuration
└── test/
    └── java/com/example/demo/
        └── BookControllerTest.java   # Integration tests
```

## Database Schema

The `Book` entity has the following fields:
- `id` (Long, auto-generated) - Primary key
- `title` (String, required, max 255 chars) - Book title
- `author` (String, required, max 255 chars) - Book author
- `isbn` (String, optional) - ISBN number
- `publishedYear` (Integer, optional) - Year of publication
- `publisher` (String, optional) - Publisher name

## Example Usage

### Using curl

Create a book:
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "1984",
    "author": "George Orwell",
    "isbn": "978-0451524935",
    "publishedYear": 1949,
    "publisher": "Signet Classic"
  }'
```

Get all books:
```bash
curl http://localhost:8080/api/books
```

Search by author:
```bash
curl "http://localhost:8080/api/books/search/author?author=Orwell"
```

Delete a book:
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

## License

This project is open source.