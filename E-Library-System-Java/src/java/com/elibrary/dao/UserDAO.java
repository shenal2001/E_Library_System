package com.elibrary.dao;

import com.elibrary.model.Role;
import com.elibrary.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DAO for User and Role related database operations.
 */
public class UserDAO {

    /**
     * Validates a user's login credentials.
     * @param identifier Either NIC for Member or Employee ID for Librarian.
     * @param password The user's password.
     * @param userType "member" or "librarian".
     * @return A User object if credentials are valid, otherwise null.
     */
    public User login(String identifier, String password, String userType) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql;

        // Determine which column to use for login based on user type
        if ("member".equalsIgnoreCase(userType)) {
            sql = "SELECT * FROM users u JOIN roles r ON u.role_id = r.role_id WHERE u.nic = ? AND u.password = ?";
        } else if ("librarian".equalsIgnoreCase(userType)) {
            sql = "SELECT * FROM users u JOIN roles r ON u.role_id = r.role_id WHERE u.employee_id = ? AND u.password = ?";
        } else {
            return null; // Invalid user type
        }

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, identifier);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                // User found, populate User and Role objects
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setPhone(rs.getString("phone"));
                user.setPassword(rs.getString("password")); // Be careful with passwords in real apps
                user.setEmployeeId(rs.getString("employee_id"));
                user.setNic(rs.getString("nic"));

                Role role = new Role();
                role.setRoleId(rs.getInt("role_id"));
                role.setRoleName(rs.getString("role_name"));
                user.setRole(role);

                return user;
            }
        } catch (SQLException e) {
            System.err.println("UserDAO Login Error: " + e.getMessage());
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
        return null; // Return null if login fails
    }

    /**
     * Adds a new user (Librarian or Member) to the database.
     * @param user The User object to be added.
     * @return true if the user was added successfully, false otherwise.
     */
    public boolean addUser(User user) {
        Connection conn = null;
        PreparedStatement ps = null;
        String sql = "INSERT INTO users (name, phone, password, employee_id, nic, role_id) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getPassword());
            
            // Handle nullable fields for employeeId and nic based on role
            if ("Librarian".equals(user.getRole().getRoleName())) {
                ps.setString(4, user.getEmployeeId());
                ps.setNull(5, java.sql.Types.VARCHAR); // Set NIC to null
                ps.setInt(6, 1); // Role ID for Librarian
            } else { // Member
                ps.setNull(4, java.sql.Types.VARCHAR); // Set Employee ID to null
                ps.setString(5, user.getNic());
                ps.setInt(6, 2); // Role ID for Member
            }

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("UserDAO addUser Error: " + e.getMessage());
            return false;
        } finally {
            // Close resources
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                 System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
    
     /**
     * Updates an existing user's personal information.
     * @param user The user object containing the updated information.
     * @return true if the update was successful, false otherwise.
     */
    public boolean updateUser(User user) {
        Connection conn = null;
        PreparedStatement ps = null;
        // Password is not updated here for security. Can add if needed.
        String sql = "UPDATE users SET name = ?, phone = ?, employee_id = ?, nic = ? WHERE user_id = ?";

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getEmployeeId());
            ps.setString(4, user.getNic());
            ps.setInt(5, user.getUserId());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("UserDAO updateUser Error: " + e.getMessage());
            return false;
        } finally {
            // Close resources
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
}