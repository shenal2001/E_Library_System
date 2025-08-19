package com.elibrary.controller;

import com.elibrary.dao.BookDAO;
import com.elibrary.model.Book;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class BookServlet extends HttpServlet {

    private BookDAO bookDAO;

    @Override
    public void init() {
        bookDAO = new BookDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // To keep things simple, we'll have doPost call doGet.
        // This means both GET and POST requests are handled by the same logic.
        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // We look for a parameter named 'action' to decide what to do.
        String action = request.getParameter("action");
        if (action == null) {
            action = "list"; // The default action is to list all books.
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertBook(request, response);
                    break;
                case "delete":
                    deleteBook(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateBook(request, response);
                    break;
                case "listForMembers":
                    listBooksForMembers(request, response);
                    break;
                default:
                    listBooks(request, response);
                    break;
            }
        } catch (SQLException ex) {
            // In a real app, you would have a dedicated error page.
            throw new ServletException(ex);
        }
    }

    // --- METHOD TO LIST ALL BOOKS ---
    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<Book> bookList = bookDAO.getAllBooks();
        request.setAttribute("bookList", bookList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("book_list.jsp");
        dispatcher.forward(request, response);
    }

    // --- METHOD TO SHOW THE "ADD NEW BOOK" FORM ---
    // This method just forwards the user to the form page.
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("book_form.jsp");
        dispatcher.forward(request, response);
    }

    // --- METHOD TO SHOW THE "EDIT BOOK" FORM ---
    // This method fetches the existing book data first and then forwards to the form page.
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Book existingBook = bookDAO.getBookByID(id);
        request.setAttribute("book", existingBook); // Put the book object in the request
        RequestDispatcher dispatcher = request.getRequestDispatcher("book_form.jsp");
        dispatcher.forward(request, response); // The form will use the 'book' attribute to pre-fill fields
    }

    // --- METHOD TO HANDLE THE INSERTION OF A NEW BOOK ---
    private void insertBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String genre = request.getParameter("genre");
        int copies = Integer.parseInt(request.getParameter("copies"));

        Book newBook = new Book();
        newBook.setTitle(title);
        newBook.setAuthor(author);
        newBook.setGenre(genre);
        newBook.setCopiesAvailable(copies);
        bookDAO.addBook(newBook);
        response.sendRedirect("BookServlet?action=list"); // Redirect back to the list
    }

    // --- METHOD TO HANDLE THE UPDATE OF AN EXISTING BOOK ---
    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String genre = request.getParameter("genre");
        int copies = Integer.parseInt(request.getParameter("copies"));

        Book book = new Book();
        book.setBookId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setCopiesAvailable(copies);

        bookDAO.updateBook(book);
        response.sendRedirect("BookServlet?action=list");
    }

    // --- METHOD TO HANDLE DELETING A BOOK ---
    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        bookDAO.deleteBook(id);
        response.sendRedirect("BookServlet?action=list");
    }
    
    private void listBooksForMembers(HttpServletRequest request, HttpServletResponse response)
        throws SQLException, IOException, ServletException {
    List<Book> bookList = bookDAO.getAllBooks();
    request.setAttribute("bookList", bookList);
    // Note: we forward to a DIFFERENT jsp file than the admin list.
    RequestDispatcher dispatcher = request.getRequestDispatcher("member_book_view.jsp");
    dispatcher.forward(request, response);
}
}