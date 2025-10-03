package com.mycompany.hpms;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String pass = request.getParameter("password");

        // Simple hardcoded login check for demonstration
        if ("admin".equals(username) && "admin123".equals(pass)) {
            // If login is successful, create a session
            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            
            // Redirect to a dashboard page
            response.sendRedirect("dashboard.jsp");
        } else {
            // If login fails, redirect back to the login page with an error
            response.sendRedirect("index.html?error=1");
        }
    }
}
