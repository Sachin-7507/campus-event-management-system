<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="org.techhub.Model.StudentModel" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<style>
.profile-container {
    max-width: 500px;
    margin: 40px auto;
}

.profile-card {
    background: #ffffff;
    border-radius: 10px;
    border: 1px solid #e5e7eb;
    box-shadow: 0 4px 10px rgba(0,0,0,0.05);
}

.profile-header {
    padding: 25px;
    border-bottom: 1px solid #e5e7eb;
    text-align: center;
}

.profile-icon {
    width: 70px;
    height: 70px;
    border-radius: 50%;
    background-color: #1f2937;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 auto 10px;
}

.profile-header h5 {
    margin-bottom: 0;
    font-weight: 600;
}

.profile-body {
    padding: 25px;
}

.form-label {
    font-size: 13px;
    color: #6b7280;
    margin-bottom: 3px;
}

.form-control {
    background-color: #f9fafb;
}

</style>
</head>

<body>

<%
StudentModel s = (StudentModel) request.getAttribute("student");
%>

<div class="profile-container">

<% if (s != null) { %>

    <div class="profile-card">

        <!-- Header -->
        <div class="profile-header">
            <div class="profile-icon">
                <i class="bi bi-person-circle" style="font-size:2.5rem;color:#fff;"></i>
            </div>
            <h5><%= s.getName() %></h5>
            <small class="text-muted">Student Profile</small>
        </div>

        <!-- Body -->
        <div class="profile-body">

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="text" class="form-control" value="<%= s.getEmail() %>" readonly>
            </div>

            <div class="mb-3">
                <label class="form-label">Department</label>
                <input type="text" class="form-control" value="<%= s.getDept() %>" readonly>
            </div>

            <div class="mb-3">
                <label class="form-label">Contact</label>
                <input type="text" class="form-control" value="<%= s.getContact() %>" readonly>
            </div>

        </div>

    </div>

<% } else { %>

    <div class="alert alert-danger text-center">
        Profile data not found
    </div>

<% } %>

</div>

</body>
</html>
