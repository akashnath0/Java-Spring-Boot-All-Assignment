package dev.akash.assignment.Service;

import DTO.PublicationSummary;
import dev.akash.assignment.Entity.Book;
import dev.akash.assignment.Entity.Genre;
import dev.akash.assignment.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public Book createBook(Book book) {
        return repository.save(book);
    }

    public List<Book> findAllBook() {
        return repository.findAll();
    }

    public Optional<Book> findBookById(Long id) {
        return repository.findById(id);
    }

    public Book updateBook(Book book, Long id) {
        Book books = repository.findById(id).orElse(null);

        if(books == null) {
            return null;
        }

        books.setTitle(book.getTitle());
        books.setAuthor(book.getAuthor());
        books.setPublication(book.getPublication());
        books.setPublicationYear(book.getPublicationYear());
        books.setAvailableCopies(book.getAvailableCopies());
        books.setGenre(book.getGenre());

        return repository.save(books);

    }

    public void deleteBook(Long id) {
         repository.deleteById(id);
    }

    public List<Book> getByAuthor(String author) {
        return repository.findByAuthorIgnoreCase(author);
    }

    public List<Book> findBookByGenre(Genre genre) {
        return repository.findByGenre(genre);
    }

    public List<Book> getByPublication(String publication) {
        return repository.findByPublicationIgnoreCase(publication);
    }

    public PublicationSummary publicationSummary(String publication) {

        List<Book> books = repository.findByPublicationIgnoreCase(publication);

        int copies = books.stream()
                .mapToInt(Book::getAvailableCopies)
                .sum();

        return new PublicationSummary(books.size(), copies);
    }

    public long totalGenreBooks(Genre genre) {
        return repository.countByGenre(genre);
    }

}
