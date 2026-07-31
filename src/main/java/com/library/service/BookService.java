package com.library.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.library.model.Book;
import java.util.List;
import java.util.Optional;

import com.library.repository.BookRepository;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Optional<Book> getBookById(Long id){
        return bookRepository.findById(id);
    }
    public Book addBook(Book book){
        return bookRepository.save(book);
    }
    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
    public List<Book> getBooksByAuthor(String author){
        return bookRepository.findByAuthor(author);
    }

    public List<Book> getBookByAvailableCopies(int availableCopies){
        return bookRepository.findByAvailableCopies(availableCopies);
    }
}
