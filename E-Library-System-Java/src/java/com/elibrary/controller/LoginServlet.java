package com.elibrary.controller;

import com.elibrary.dao.UserDAO;
import com.elibrary.model.User;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Handles login for both Librarians and Members.
 */
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO;

    // This method is called once when the servlet is first created.
    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve form parameters from the JSP page
        String identifier = request.getParameter("identifier"); // This can be NIC or Employee ID
        String password = request.getParameter("password");
        String userType = request.getParameter("userType"); // "member" or "librarian"

        // 2. Call the DAO method to validate the user
        User user = userDAO.login(identifier, password, userType);

        // 3. Decide where to go next
        if (user != null) {
            // --- LOGIN SUCCESS ---
            
            // Create a new session for the user
            HttpSession session = request.getSession();
            // Store the entire user object in the session. This is how we know they are logged in.
            session.setAttribute("user", user); 
            
            // Set a session timeout (e.g., 30 minutes)
            session.setMaxInactiveInterval(30 * 60);

            // Redirect to the appropriate dashboard based on the user's role
            if ("Librarian".equals(user.getRole().getRoleName())) {
                response.sendRedirect("librarian_dashboard.jsp");
            } else {
                response.sendRedirect("member_dashboard.jsp");
            }
        } else {
            // --- LOGIN FAILED ---
            
            // Set an error message in the request scope
            request.setAttribute("errorMessage", "Invalid credentials. Please try again.");
            
            // Forward the request back to the login page to display the error
            RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    // It's good practice to have the doGet method call the doPost method.
    // This allows you to test the servlet logic by simply typing the URL in the browser if needed.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}