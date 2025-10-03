package com.mycompany.hpms;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SearchPatientServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get the ID and name from the search form
        int patientId = Integer.parseInt(request.getParameter("patient_id"));
        String patientName = request.getParameter("patient_name");
        
        List<Patient> patientList = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        
        try {
            // Create a safe SQL query with placeholders (?)
            String sql = "SELECT * FROM patients WHERE id = ? AND name LIKE ?";
            
            // Use PreparedStatement to safely insert the search terms
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            pstmt.setString(2, "%" + patientName + "%"); // Using LIKE for partial name matches
            
            ResultSet rs = pstmt.executeQuery();
            
            // Check if a patient was found and create a Patient object
            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                String diagnosis = rs.getString("diagnosis");
                String admissionDate = rs.getString("admission_date");
                
                Patient patient = new Patient(id, name, age, gender, diagnosis, admissionDate);
                patientList.add(patient); // Add the single found patient to the list
            }
            
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Set the list (which will have 0 or 1 patient) as an attribute
        request.setAttribute("patientList", patientList);
        
        // Forward to the same patient history page to display the result
        RequestDispatcher dispatcher = request.getRequestDispatcher("patient_history.jsp");
        dispatcher.forward(request, response);
    }
}