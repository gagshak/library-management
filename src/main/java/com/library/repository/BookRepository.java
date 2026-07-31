package com.library.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.library.model.Book;
import java.util.List;
public interface BookRepository extends JpaRepository<Book , Long> {

    List<Book> findByAuthor(String author);
    List<Book> findByAvailableCopies (int availableCopies);

}
