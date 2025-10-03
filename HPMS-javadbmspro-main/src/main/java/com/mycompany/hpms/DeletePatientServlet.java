package com.mycompany.hpms;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DeletePatientServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get the patient ID from the URL link (?id=...)
        int patientId = Integer.parseInt(request.getParameter("id"));
        
        Connection conn = DBConnection.getConnection();
        
        try {
            // Create a safe SQL DELETE statement
            String sql = "DELETE FROM patients WHERE id = ?";
            
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            
            // Execute the delete command
            pstmt.executeUpdate();
            
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // After deleting, redirect the user back to the main patient list
        // This will run the PatientHistoryServlet again to get the updated list
        response.sendRedirect("PatientHistoryServlet");
    }
}