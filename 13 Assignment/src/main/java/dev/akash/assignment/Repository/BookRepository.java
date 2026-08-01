package dev.akash.assignment.Repository;

import dev.akash.assignment.Entity.Book;
import dev.akash.assignment.Entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByGenre(Genre genre);

    List<Book> findByPublicationIgnoreCase(String publication);

    List<Book> findByAuthorIgnoreCase(String author);


    long countByGenre(Genre genre);

}
