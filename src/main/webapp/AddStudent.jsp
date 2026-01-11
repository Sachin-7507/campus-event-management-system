<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register Student</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f9;
        }
        .card {
            border: none;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.08);
        }
        .form-label {
            font-weight: 500;
        }
    </style>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">

    <div class="col-md-6">

        <div class="card p-4">

            <h4 class="text-center mb-4 text-primary fw-bold">
                📝 Add New Student
            </h4>

            <form action="addStudent" method="post">

                <div class="mb-3">
                    <label class="form-label">Student Name</label>
                    <input type="text" name="name" class="form-control" placeholder="Enter student name" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" placeholder="Enter email" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Department</label>
                    <input type="text" name="dept" class="form-control" placeholder="Enter department" required>
                </div>

                <div class="mb-4">
                    <label class="form-label">Contact Number</label>
                    <input type="number" name="contact" class="form-control" placeholder="Enter contact number" required>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="AdminDashboard.jsp" class="btn btn-outline-secondary">
                        Cancel
                    </a>

                    <button type="submit" class="btn btn-primary px-4">
                        Register
                    </button>
                </div>

            </form>

        </div>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
<%
String msg = (String) request.getAttribute("msg");
if (msg != null) {
%>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
<script>
document.addEventListener("DOMContentLoaded", function () {
    <% if ("success".equals(msg)) { %>
        Swal.fire({
            icon: 'success',
            title: 'Student Registered!',
            text: 'The student has been successfully added.',
            confirmButtonColor: '#198754'
        });
    <% } else if ("fail".equals(msg)) { %>
        Swal.fire({
            icon: 'error',
            title: 'Registration Failed',
            text: 'Failed to add student. Please try again.',
            confirmButtonColor: '#dc3545'
        });
    <% } %>
});
</script>
<%
}
%>


</body>
</html>
