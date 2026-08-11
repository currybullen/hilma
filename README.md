# Book Management API

A Spring Boot REST API for managing books, backed by an in-memory H2 database and structured
using hexagonal (ports & adapters) architecture.

## Architecture

```
com.example.demo
├── domain                     # Core business logic — no framework dependencies
│   ├── model                  # Book (domain entity)
│   └── port
│       ├── in                 # Inbound ports (use case interfaces + commands)
│       └── out                # Outbound ports (repository interface)
├── application
│   └── service                # Use case implementations (BookService)
└── adapter
    ├── in
    │   └── web                # Inbound adapter: REST controller, request/response DTOs
    └── out
        └── persistence         # Outbound adapter: JPA entity, Spring Data repository
```

- **Domain** holds the `Book` model and the ports (interfaces) that define how the outside
  world talks to it (`CreateBookUseCase`, `GetBookUseCase`, `DeleteBookUseCase`) and what it
  needs from the outside world (`BookRepositoryPort`). It has no Spring or JPA dependencies.
- **Application** implements the inbound ports using the outbound port, containing the actual
  business logic.
- **Adapters** plug into the ports: the web adapter translates HTTP requests into port calls,
  and the persistence adapter implements `BookRepositoryPort` using Spring Data JPA, keeping
  JPA entities separate from the domain model.

## API Endpoints

| Method | Path                       | Description                  |
|--------|----------------------------|-------------------------------|
| POST   | `/api/books`                | Create a new book             |
| GET    | `/api/books`                | Get all books                 |
| GET    | `/api/books/{id}`           | Get a book by ID              |
| GET    | `/api/books/search/author`  | Search books by author        |
| GET    | `/api/books/search/title`   | Search books by title         |
| GET    | `/api/books/search/year`    | Search books by published year|
| DELETE | `/api/books/{id}`           | Delete a book by ID           |

### Example: create a book

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"The Great Gatsby","author":"F. Scott Fitzgerald","isbn":"978-0743273565","publishedYear":1925,"publisher":"Scribner"}'
```

## Running

```bash
./gradlew bootRun
```

## Testing

```bash
./gradlew test
```
