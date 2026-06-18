package com.library.model;
import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String genre;
    private int year;

    public Book(){}

    public Book(String title, String author, String genre, int year){
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
    }

    public Long getId(){return id;}
    public String getTitle(){return title;}
    public String getAuthor(){return author;}
    public String getGenre(){return genre;}
    public int getYear(){return year;}

}
