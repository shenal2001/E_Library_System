package com.elibrary.model;

import java.io.Serializable;

/**
 * JavaBean class for the 'books' table.
 */
public class Book implements Serializable {

    // Private fields
    private int bookId;
    private String title;
    private String author;
    private String genre;
    private int copiesAvailable;

    // Public no-argument constructor
    public Book() {
    }
    
    // Getters and Setters

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getCopiesAvailable() {
        return copiesAvailable;
    }

    public void setCopiesAvailable(int copiesAvailable) {
        this.copiesAvailable = copiesAvailable;
    }
}