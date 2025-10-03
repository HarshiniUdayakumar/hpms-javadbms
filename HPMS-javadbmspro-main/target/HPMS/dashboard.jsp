<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HPMS - Dashboard</title>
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

        .cards-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 1.5rem;
        }

        .card {
            background: #ffffff;
            border-radius: 10px;
            box-shadow: 0 8px 16px rgba(0, 0, 0, 0.1);
            padding: 2rem;
            text-align: center;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 12px 24px rgba(0, 0, 0, 0.15);
        }

        .card-icon {
            font-size: 3rem;
            margin-bottom: 1rem;
        }

        .card a {
            text-decoration: none;
            color: #333;
            font-size: 1.2rem;
            font-weight: 600;
        }
        
        .card a::after {
            content: '';
            display: block;
            width: 30px;
            height: 3px;
            background-color: #667eea;
            margin: 0.5rem auto 0;
            transition: width 0.3s;
        }
        
        .card:hover a::after {
            width: 60px;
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
    %>

    <div class="sidebar">
        <div class="sidebar-header">
            <h2>HPMS</h2>
        </div>
        <nav class="nav-menu">
            <a href="dashboard.jsp" class="active">Dashboard</a>
            <a href="add_patient.html">Add Patient</a>
            <a href="search_patient.html">Search Patient</a>
            <a href="PatientHistoryServlet">View All Patients</a>
        </nav>
    </div>

    <div class="main-content">
        <header class="header">
            <h1>Dashboard</h1>
            <div class="user-info">
                Welcome, <%= session.getAttribute("username") %>!
            </div>
        </header>

        <main class="content-area">
            <div class="cards-container">
                
                <div class="card">
                    <div class="card-icon">➕</div>
                    <a href="add_patient.html">Add New Patient</a>
                </div>

                <div class="card">
                    <div class="card-icon">🔍</div>
                    <a href="search_patient.html">Search for a Patient</a>
                </div>
                
                <div class="card">
                    <div class="card-icon">📋</div>
                    <a href="PatientHistoryServlet">View All Patients</a>
                </div>

                <div class="card">
                    <div class="card-icon">👨‍⚕️</div>
                    <a href="DoctorRecordsServlet">View Doctor Records</a>
                </div>

            </div>
        </main>
    </div>

</body>
</html>