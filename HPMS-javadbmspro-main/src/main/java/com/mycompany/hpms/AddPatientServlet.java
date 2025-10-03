package com.mycompany.hpms;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddPatientServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get all the patient details from the form
        String name = request.getParameter("patient_name");
        int age = Integer.parseInt(request.getParameter("patient_age"));
        String gender = request.getParameter("patient_gender");
        String diagnosis = request.getParameter("patient_diagnosis");
        String admissionDate = request.getParameter("admission_date");
        
        Connection conn = DBConnection.getConnection();
        
        try {
            // Create an SQL INSERT statement
            String sql = "INSERT INTO patients (name, age, gender, diagnosis, admission_date) VALUES (?, ?, ?, ?, ?)";
            
            // Use PreparedStatement to safely insert data
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, gender);
            pstmt.setString(4, diagnosis);
            pstmt.setString(5, admissionDate);
            
            // Execute the statement
            pstmt.executeUpdate();
            
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // After adding the patient, redirect back to the dashboard
        response.sendRedirect("dashboard.jsp");
    }
}
