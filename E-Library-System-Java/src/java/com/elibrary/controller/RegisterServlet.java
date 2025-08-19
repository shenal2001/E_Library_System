package com.elibrary.controller;

import com.elibrary.dao.UserDAO;
import com.elibrary.model.Role;
import com.elibrary.model.User;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Retrieve all registration parameters
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String userType = request.getParameter("userType"); // "member" or "librarian"
        String employeeId = request.getParameter("employeeId"); // Can be null
        String nic = request.getParameter("nic");               // Can be null

        // 2. Basic Server-side Validation
        if (!password.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Passwords do not match.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
            dispatcher.forward(request, response);
            return; // Stop further processing
        }
        
        // 3. Create Model objects (JavaBeans) and populate them
        User newUser = new User();
        newUser.setName(name);
        newUser.setPhone(phone);
        newUser.setPassword(password); // In a real app, you MUST hash the password first!
        
        Role role = new Role();
        if ("librarian".equals(userType)) {
            role.setRoleName("Librarian");
            newUser.setEmployeeId(employeeId);
        } else {
            role.setRoleName("Member");
            newUser.setNic(nic);
        }
        newUser.setRole(role);
        
        // 4. Call DAO to add the user to the database
        boolean isRegistered = userDAO.addUser(newUser);
        
        // 5. Redirect based on success or failure
        if (isRegistered) {
            // On success, redirect to the login page with a success message
            response.sendRedirect("login.jsp?success=true");
        } else {
            // On failure, forward back to the register page with an error
            request.setAttribute("errorMessage", "Registration failed. The NIC or Employee ID might already exist.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
            dispatcher.forward(request, response);
        }
    }
}