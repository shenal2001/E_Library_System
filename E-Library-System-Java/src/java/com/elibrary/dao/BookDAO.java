package com.elibrary.dao;

import com.elibrary.model.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY title";
        // Using try-with-resources to automatically close connections
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book();
                book.setBookId(rs.getInt("book_id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setGenre(rs.getString("genre"));
                book.setCopiesAvailable(rs.getInt("copies_available"));
                books.add(book);
            }
        } catch (SQLException e) {
            System.err.println("BookDAO getAllBooks Error: " + e.getMessage());
        }
        return books;
    }
    
    /**
     * Fetches a single book from the database by its ID. 
     * THIS IS THE MISSING METHOD.
     * @param bookId The ID of the book to find.
     * @return A Book object if found, otherwise null.
     */
    public Book getBookByID(int bookId) {
        Book book = null;
        String sql = "SELECT * FROM books WHERE book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    book = new Book();
                    book.setBookId(rs.getInt("book_id"));
                    book.setTitle(rs.getString("title"));
                    book.setAuthor(rs.getString("author"));
                    book.setGenre(rs.getString("genre"));
                    book.setCopiesAvailable(rs.getInt("copies_available"));
                }
            }
        } catch (SQLException e) {
            System.err.println("BookDAO getBookByID Error: " + e.getMessage());
        }
        return book;
    }

    public boolean addBook(Book book) {
        String sql = "INSERT INTO books (title, author, genre, copies_available) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre());
            ps.setInt(4, book.getCopiesAvailable());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("BookDAO addBook Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateBook(Book book) {
        String sql = "UPDATE books SET title = ?, author = ?, genre = ?, copies_available = ? WHERE book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre());
            ps.setInt(4, book.getCopiesAvailable());
            ps.setInt(5, book.getBookId());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("BookDAO updateBook Error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteBook(int bookId) {
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, bookId);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("BookDAO deleteBook Error: " + e.getMessage());
            return false;
        }
    }
}