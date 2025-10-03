package com.mycompany.hpms;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DoctorRecordsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Doctor> doctorList = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        
        try {
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM doctors";
            ResultSet rs = stmt.executeQuery(sql);
            
            // Loop through the results and create Doctor objects
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String specialization = rs.getString("specialization");
                
                Doctor doctor = new Doctor(id, name, specialization);
                doctorList.add(doctor);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Set the list as an attribute and forward to the JSP page
        request.setAttribute("doctorList", doctorList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("doctor_records.jsp");
        dispatcher.forward(request, response);
    }
}