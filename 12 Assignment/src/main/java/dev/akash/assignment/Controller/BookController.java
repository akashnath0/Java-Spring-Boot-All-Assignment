package dev.akash.assignment.Controller;

import dev.akash.assignment.Entity.Book;
import dev.akash.assignment.Entity.Genre;
import dev.akash.assignment.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    // 1. Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // 2. Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {

        Optional<Book> book = bookRepository.findById(id);

        if (book.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(book.get());
    }

    // 3. Add new book
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {

        Book savedBook = bookRepository.save(book);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBook);
    }

    // 4. Update book
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id,
                                           @RequestBody Book book) {

        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Book existingBook = optionalBook.get();

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPublication(book.getPublication());
        existingBook.setPublicationYear(book.getPublicationYear());
        existingBook.setAvailableCopies(book.getAvailableCopies());
        existingBook.setGenre(book.getGenre());

        return ResponseEntity.ok(bookRepository.save(existingBook));
    }

    // 5. Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer id) {

        if (!bookRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found.");
        }

        bookRepository.deleteById(id);

        return ResponseEntity.ok("Book deleted successfully.");
    }

    // 6. Find books by author (Java Stream)
    @GetMapping("/author/{authorName}")
    public ResponseEntity<List<Book>> findBookByAuthor(
            @PathVariable String authorName) {

        List<Book> books = bookRepository.findAll()
                .stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .toList();

        return ResponseEntity.ok(books);
    }

    // 7. Find books by genre (Java Stream)
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Book>> findBookByGenre(
            @PathVariable Genre genre) {

        List<Book> books = bookRepository.findAll()
                .stream()
                .filter(book -> book.getGenre() == genre)
                .toList();

        return ResponseEntity.ok(books);
    }

    // 8. Find books by publication (Java Stream)
    @GetMapping("/publication/{publication}")
    public ResponseEntity<List<Book>> findBookByPublication(
            @PathVariable String publication) {

        List<Book> books = bookRepository.findAll()
                .stream()
                .filter(book -> book.getPublication().equalsIgnoreCase(publication))
                .toList();

        return ResponseEntity.ok(books);
    }

    // 9. Publication Summary (Java Stream)
    @GetMapping("/publication/{publication}/summary")
    public ResponseEntity<Map<String, Object>> getPublicationSummary(
            @PathVariable String publication) {

        List<Book> books = bookRepository.findAll()
                .stream()
                .filter(book -> book.getPublication().equalsIgnoreCase(publication))
                .toList();

        long totalBooks = books.size();

        int totalAvailableCopies = books.stream()
                .mapToInt(Book::getAvailableCopies)
                .sum();

        Map<String, Object> summary = new HashMap<>();
        summary.put("publication", publication);
        summary.put("totalBooks", totalBooks);
        summary.put("totalAvailableCopies", totalAvailableCopies);

        return ResponseEntity.ok(summary);
    }

}