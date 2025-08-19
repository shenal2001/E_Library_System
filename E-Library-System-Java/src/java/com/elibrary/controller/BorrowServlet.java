package com.elibrary.controller;

import com.elibrary.dao.BookDAO;
import com.elibrary.dao.BorrowedBookDAO;
import com.elibrary.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.annotation.WebServlet; // <-- 1. IMPORT THIS

/**
 * Handles all logic for when a member tries to borrow a book.
 * Mapped to the URL pattern "/BorrowServlet".
 */
@WebServlet(name = "BorrowServlet", urlPatterns = {"/BorrowServlet"}) // <-- 2. ADD THIS ANNOTATION
public class BorrowServlet extends HttpServlet {

    private BorrowedBookDAO borrowedBookDAO;
    private BookDAO bookDAO;
    private static final int BORROW_LIMIT = 3; // The maximum number of books a member can borrow

    @Override
    public void init() {
        borrowedBookDAO = new BorrowedBookDAO();
        bookDAO = new BookDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Security Check: Ensure a user is logged in and is a member.
        if (session == null || session.getAttribute("user") == null || !"Member".equals(((User) session.getAttribute("user")).getRole().getRoleName())) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getUserId();
        int bookId = Integer.parseInt(request.getParameter("id"));

        // Business Rule 1: Check if user has reached the borrow limit
        int currentBorrows = borrowedBookDAO.getBorrowedBookCountByUserId(userId);
        if (currentBorrows >= BORROW_LIMIT) {
            // Redirect with an error message
            response.sendRedirect("available_books.jsp?error=limitReached");
            return;
        }

        // Business Rule 2: (This is implicitly handled by the transaction)
        // The DAO method will fail if copies_available is 0.

        // Perform the borrow transaction
        boolean success = borrowedBookDAO.borrowBookTransaction(userId, bookId);

        if (success) {
            // Redirect with a success message
            response.sendRedirect("available_books.jsp?borrowSuccess=true");
        } else {
            // Redirect with a generic error message
            response.sendRedirect("available_books.jsp?error=notAvailable");
        }
    }
}