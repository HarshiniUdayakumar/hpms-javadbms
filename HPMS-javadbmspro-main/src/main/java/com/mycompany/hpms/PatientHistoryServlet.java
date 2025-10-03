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

public class PatientHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Patient> patientList = new ArrayList<>();
        Connection conn = DBConnection.getConnection();

        try {
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM patients";
            ResultSet rs = stmt.executeQuery(sql);

            // Loop through the results and create Patient objects
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                String diagnosis = rs.getString("diagnosis");
                String admissionDate = rs.getString("admission_date");

                Patient patient = new Patient(id, name, age, gender, diagnosis, admissionDate);
                patientList.add(patient);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Set the list as an attribute and forward to the JSP page
        request.setAttribute("patientList", patientList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("patient_history.jsp");
        dispatcher.forward(request, response);
    }
}