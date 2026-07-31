package com.library.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "borrows")
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private LocalDate borrowDate;

    private LocalDate returnDate;

    public Borrow(){}

   public Borrow(User user, Book book, LocalDate borrowDate){
        this.user = user;
        this.book = book;
        this.borrowDate = borrowDate;
    }

    public Long getId(){return id;}
    public User getUser(){return user;}
    public Book getBook(){return book;}

    public LocalDate getBorrowDate(){return borrowDate;}

    public LocalDate getReturnDate(){return returnDate;}

    public void setReturnDate(LocalDate returnDate){this.returnDate = returnDate;}
}
