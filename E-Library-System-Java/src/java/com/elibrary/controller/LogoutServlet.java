package com.elibrary.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get the current session, but don't create a new one if it doesn't exist.
        HttpSession session = request.getSession(false);
        
        // 2. Check if a session exists before trying to invalidate it.
        if (session != null) {
            session.invalidate(); // This clears all data from the session.
        }
        
        // 3. Redirect the user to the homepage or login page.
        response.sendRedirect("index.jsp");
    }
}