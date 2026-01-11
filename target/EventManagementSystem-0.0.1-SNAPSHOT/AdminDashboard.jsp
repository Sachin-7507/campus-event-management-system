<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet">

<style>
  body {
    background-color: #f4f6f9;
  }
  .sidebar {
    min-height: calc(100vh - 110px);
    background-color: #1f2933;
  }
  .sidebar a {
    color: #e5e7eb;
    text-decoration: none;
    display: block;
    padding: 12px 20px;
    border-bottom: 1px solid #2f3b47;
  }
  .sidebar a:hover {
    background-color: #374151;
  }
  .header {
    background: linear-gradient(90deg, #1d4ed8, #2563eb);
    color: white;
    padding: 15px 30px;
  }
  .footer {
    background-color: #1f2933;
    color: #d1d5db;
    text-align: center;
    padding: 10px;
  }
  .content-card {
    background: white;
    border-radius: 10px;
    padding: 25px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.08);
  }
</style>

</head>
<body>

<!-- Header -->
<div class="header d-flex justify-content-between align-items-center">
  <h5 class="mb-0">Campus Event Management – Admin</h5>
  <a href="logout" class="btn btn-light btn-sm">Logout</a>
</div>

<div class="container-fluid">
  <div class="row">

    <!-- Sidebar -->
    <div class="col-md-3 col-lg-2 sidebar p-0">

      <a href="adminDashboard.jsp">Dashboard</a>

      <!-- Event Master -->
      <a data-bs-toggle="collapse" href="#eventMenu">Event Master</a>
      <div class="collapse ps-3" id="eventMenu">
        <a href="addEvent.jsp">Add Event</a>
        <a href="viewEvents.jsp">View Events</a>
        <a href="updateEvent.jsp">Update Event</a>
      </div>

      <!-- Student Master -->
      <a data-bs-toggle="collapse" href="#studentMenu">Student Master</a>
      <div class="collapse ps-3" id="studentMenu">
        <a href="registerStudent.jsp">Register Student</a>
        <a href="viewStudents.jsp">View Students</a>
        <a href="updateStudent.jsp">Update Student</a>
        <a href="deleteStudent.jsp">Delete Student</a>
      </div>

    </div>

    <!-- Main Content -->
    <div class="col-md-9 col-lg-10 p-4">
      <div class="content-card">
        <h4>Welcome, Admin 👋</h4>
        <p>
          Use the sidebar to manage campus events and student records efficiently.
          This dashboard allows you to control all event and student-related
          activities from one central panel.
        </p>

        <!-- Quick Stats -->
        <div class="row mt-4">
          <div class="col-md-4">
            <div class="card text-center shadow-sm">
              <div class="card-body">
                <h5>Total Events</h5>
                <h3>12</h3>
              </div>
            </div>
          </div>
          <div class="col-md-4">
            <div class="card text-center shadow-sm">
              <div class="card-body">
                <h5>Registered Students</h5>
                <h3>250</h3>
              </div>
            </div>
          </div>
          <div class="col-md-4">
            <div class="card text-center shadow-sm">
              <div class="card-body">
                <h5>Upcoming Events</h5>
                <h3>5</h3>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>

  </div>
</div>

<!-- Footer -->
<div class="footer">
  © 2025 Campus Event Management System | Admin Panel
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
