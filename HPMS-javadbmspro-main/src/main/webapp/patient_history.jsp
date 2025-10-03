<%@page import="com.mycompany.hpms.Patient"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HPMS - Patient History</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Poppins', sans-serif;
            background-color: #f4f7f6;
            display: flex;
        }

        .sidebar {
            width: 250px;
            background: linear-gradient(180deg, #667eea, #764ba2);
            color: white;
            min-height: 100vh;
            padding: 1.5rem;
        }

        .sidebar-header {
            text-align: center;
            margin-bottom: 2rem;
        }
        
        .sidebar-header h2 {
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 10px;
            font-size: 1.5rem;
        }
        
        .sidebar-header h2::before {
            content: '🏥';
            font-size: 2rem;
        }

        .nav-menu a {
            display: block;
            color: white;
            text-decoration: none;
            padding: 1rem;
            border-radius: 8px;
            margin-bottom: 0.5rem;
            transition: background-color 0.3s;
        }

        .nav-menu a:hover, .nav-menu a.active {
            background-color: rgba(255, 255, 255, 0.2);
        }

        .main-content {
            flex: 1;
            display: flex;
            flex-direction: column;
        }

        .header {
            background-color: #ffffff;
            padding: 1.5rem 2rem;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
            z-index: 10;
        }

        .header h1 {
            margin: 0;
            font-size: 1.8rem;
            font-weight: 600;
            color: #333;
        }
        
        .user-info {
            font-weight: 500;
        }

        .content-area {
            padding: 2rem;
            flex: 1;
            overflow-y: auto;
        }
        
        .table-container {
            background-color: #ffffff;
            padding: 2rem;
            border-radius: 10px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.1);
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 1.5rem;
        }
        
        th, td {
            padding: 1rem;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }
        
        th {
            background-color: #667eea;
            color: white;
            font-weight: 600;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        
        tr:hover {
            background-color: #f1f1f1;
        }
        
        td a {
            color: #e74c3c;
            text-decoration: none;
            font-weight: 600;
        }
        
        td a:hover {
            text-decoration: underline;
        }
        
    </style>
</head>
<body>

    <%
        // Security Check: Redirect to login if user is not logged in
        if (session.getAttribute("username") == null) {
            response.sendRedirect("index.html");
            return;
        }
        List<Patient> list = (List<Patient>) request.getAttribute("patientList");
    %>

    <div class="sidebar">
        <div class="sidebar-header">
            <h2>HPMS</h2>
        </div>
        <nav class="nav-menu">
            <a href="dashboard.jsp">Dashboard</a>
            <a href="add_patient.html">Add Patient</a>
            <a href="search_patient.html">Search Patient</a>
            <a href="PatientHistoryServlet" class="active">View All Patients</a>
        </nav>
    </div>

    <div class="main-content">
        <header class="header">
            <h1>Patient History</h1>
            <div class="user-info">
                Welcome, <%= session.getAttribute("username") %>!
            </div>
        </header>

        <main class="content-area">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Gender</th>
                            <th>Diagnosis</th>
                            <th>Admission Date</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Patient p : list) { %>
                        <tr>
                            <td><%= p.getId() %></td>
                            <td><%= p.getName() %></td>
                            <td><%= p.getAge() %></td>
                            <td><%= p.getGender() %></td>
                            <td><%= p.getDiagnosis() %></td>
                            <td><%= p.getAdmissionDate() %></td>
                            <td>
                                <a href="DeletePatientServlet?id=<%= p.getId() %>">Delete</a>
                                </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </main>
    </div>

</body>
</html>