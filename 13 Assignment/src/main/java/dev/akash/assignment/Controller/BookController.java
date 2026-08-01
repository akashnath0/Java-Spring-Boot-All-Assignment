package dev.akash.assignment.Controller;


import DTO.PublicationSummary;
import dev.akash.assignment.Entity.Book;
import dev.akash.assignment.Entity.Genre;
import dev.akash.assignment.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return service.createBook(book);
    }

    @GetMapping
    public List<Book> findAllBook() {
        return service.findAllBook();
    }

    @GetMapping("/{id}")
    public Optional<Book> findBookById(@PathVariable Long id) {
        return service.findBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@RequestBody Book book, @PathVariable Long id) {
        return service.updateBook(book, id);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
        return "Deleted Book";
    }

    @GetMapping("/author/{author}")
    public List<Book> getAuthorBooks(@PathVariable String author) {
        return service.getByAuthor(author);
    }

    @GetMapping("/genre/{genre}")
    public List<Book> findBookByGenre(@PathVariable Genre genre) {
        return service.findBookByGenre(genre);
    }

    @GetMapping("/publication/{publication}")
    public List<Book> getPublicationBooks(@PathVariable String publication) {
        return service.getByPublication(publication);
    }

    @GetMapping("/publication/{publication}/summary")
    public PublicationSummary publicationSummary(@PathVariable String publication) {
        return service.publicationSummary(publication);
    }

    @GetMapping("/genre/{genre}/total")
    public long totalGenreBooks(@PathVariable Genre genre) {
        return service.totalGenreBooks(genre);
    }

}
