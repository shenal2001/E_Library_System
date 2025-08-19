package com.elibrary.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.sql.Date; // Make sure to import java.sql.Date
import java.util.Calendar; // Import Calendar for setting due date

public class BorrowedBookDAO {
    
    /**
     * Counts the number of books currently borrowed by a specific user.
     * @param userId The ID of the user.
     * @return The number of books currently on loan to the user.
     */
    public int getBorrowedBookCountByUserId(int userId) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        // We count books where the return_date is NULL, meaning they are still on loan.
        String sql = "SELECT COUNT(*) FROM borrowed_books WHERE user_id = ? AND return_date IS NULL";
        int count = 0;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("BorrowedBookDAO getBorrowedBookCountByUserId Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
        return count;
    }
    
    public boolean borrowBookTransaction(int userId, int bookId) {
    Connection conn = null;
    PreparedStatement insertStmt = null;
    PreparedStatement updateStmt = null;
    String insertSQL = "INSERT INTO borrowed_books (user_id, book_id, borrow_date, due_date) VALUES (?, ?, ?, ?)";
    String updateSQL = "UPDATE books SET copies_available = copies_available - 1 WHERE book_id = ? AND copies_available > 0";

    try {
        conn = DBConnection.getConnection();
        
        // --- Start Transaction ---
        conn.setAutoCommit(false);

        // 1. Prepare and execute the UPDATE statement for the books table
        updateStmt = conn.prepareStatement(updateSQL);
        updateStmt.setInt(1, bookId);
        int rowsAffected = updateStmt.executeUpdate();

        // If no rows were affected by the update (meaning copies were 0), fail the transaction
        if (rowsAffected == 0) {
            conn.rollback(); // Undo any changes
            return false;
        }
        
        // 2. Prepare and execute the INSERT statement for the borrowed_books table
        insertStmt = conn.prepareStatement(insertSQL);
        insertStmt.setInt(1, userId);
        insertStmt.setInt(2, bookId);

        // Set borrow and due dates
        long millis = System.currentTimeMillis();
        Date borrowDate = new Date(millis);
        
        Calendar cal = Calendar.getInstance();
        cal.setTime(borrowDate);
        cal.add(Calendar.DATE, 14); // Set due date to 14 days from now
        Date dueDate = new Date(cal.getTimeInMillis());

        insertStmt.setDate(3, borrowDate);
        insertStmt.setDate(4, dueDate);
        insertStmt.executeUpdate();

        // --- End Transaction ---
        conn.commit(); // If both statements executed successfully, commit the changes
        return true;

    } catch (SQLException e) {
        System.err.println("Borrow Book Transaction Failed: " + e.getMessage());
        // If any error occurs, roll back all changes made during the transaction
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Rollback Failed: " + ex.getMessage());
            }
        }
        return false;
    } finally {
        // --- Cleanup ---
        try {
            if (insertStmt != null) insertStmt.close();
            if (updateStmt != null) updateStmt.close();
            if (conn != null) {
                conn.setAutoCommit(true); // Reset to default behavior
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

    // You would add methods for borrowBook() and returnBook() here.
    // These methods would be more complex as they need to update two tables
    // (borrowed_books and books) and should ideally be in a transaction.
}