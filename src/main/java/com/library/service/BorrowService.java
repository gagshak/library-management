package com.library.service;

import com.library.model.Borrow;
import com.library.model.User;
import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRepository;
import com.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Borrow borrowBook(Long userId ,Long bookId){
        Optional<User> optionalUser = userRepository.findById(userId);
        Optional<Book> optionalBook = bookRepository.findById(bookId);
        Optional<Borrow> optionalBorrow = borrowRepository.findByUserIdAndBookIdAndReturnDateIsNull(userId, bookId);


        if(optionalUser.isEmpty()){
            throw new RuntimeException("User not present");
        }
        if(optionalBook.isEmpty()){
            throw new RuntimeException("Book is not present for borrowing");
        }
        if(optionalBorrow.isPresent()){
            throw new RuntimeException("You can't borrow a book that's already out");
        }

        User user = optionalUser.get();
        Book book = optionalBook.get();

        if(book.getAvailableCopies()>0){
            book.setAvailableCopies(book.getAvailableCopies()-1);
            bookRepository.save(book);
        }else{
            throw new RuntimeException("No book left for borrowing");
        }

        Borrow borrowRecord = new Borrow(user,book, LocalDate.now());

        return borrowRepository.save(borrowRecord);

    }

    @Transactional
    public Borrow returnBook(Long userId , Long bookId){
         Optional<Borrow> optionalBorrow = borrowRepository.findByUserIdAndBookIdAndReturnDateIsNull(userId,bookId);

         if(optionalBorrow.isEmpty()){
             throw new RuntimeException("nothing to return");
        }
         Borrow borrow = optionalBorrow.get();

         borrow.setReturnDate(LocalDate.now());
         borrowRepository.save(borrow);

         Book book = borrow.getBook();

         book.setAvailableCopies(book.getAvailableCopies()+1);
         bookRepository.save(book);

         return borrow;
    }
}
