<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="org.techhub.Model.EventModel"%>
<%@ page import="org.techhub.Model.MyRegistrationEventModel"%>

<%
String username = (String) session.getAttribute("username");
String studentName = (String) session.getAttribute("studentName");

if (username == null) {
    response.sendRedirect("Login.jsp");
    return;
}
%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<!-- SweetAlert -->
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<!-- Custom CSS -->
<link rel="stylesheet" href="CSS/StudentDashboard.css">

</head>
<body>

<div class="d-flex flex-column flex-md-row vh-100">

    <!-- SIDEBAR / OFFCANVAS -->
    <nav class="collapse d-md-block sidebar" id="sidebarMenu">
        <div class="position-sticky">
            <!-- User Profile -->
            <div class="text-center mb-4">
                <div class="mx-auto mb-2" style="width:60px;height:60px;background-color:#374151;margin-top:10px;    border-radius:50%;display:flex;align-items:center;justify-content:center;">
                    <i class="bi bi-person-circle " style="font-size:2rem;color:#fff;"></i>
                </div>
                <h6 class="mb-0" style="font-weight:500;">Welcome,</h6>
            <h6 class="mb-0"><%= session.getAttribute("studentName") != null ? session.getAttribute("studentName") : "Student" %></h6>


            </div>

            <!-- Navigation -->
            <ul class="nav flex-column">
                <li class="nav-item mb-2">
                    <a class="nav-link d-flex align-items-center rounded px-3 py-2 active" href="StudentDashboard.jsp">
                        <i class="bi bi-speedometer2 me-2"></i>
                        <span>Dashboard</span>
                    </a>
                </li>
                <li class="nav-item mb-2">
                    <a class="nav-link d-flex align-items-center rounded px-3 py-2" href="showUpcomingEvents">
                        <i class="bi bi-calendar-event me-2"></i>
                        <span>Available Events</span>
                    </a>
                </li>
                <li class="nav-item mb-2">
                    <a class="nav-link d-flex align-items-center rounded px-3 py-2" href="getRegEvent">
                        <i class="bi bi-bookmark-check me-2"></i>
                        <span>My Registrations</span>
                    </a>
                </li>
                <li class="nav-item mb-2">
                    <a class="nav-link d-flex align-items-center rounded px-3 py-2" href="myProfile">
                        <i class="bi bi-person-circle me-2"></i>
                        <span>Profile</span>
                    </a>
                </li>
                <li class="nav-item mt-4">
                    <a class="nav-link d-flex align-items-center rounded px-3 py-2 text-danger" href="logout">
                        <i class="bi bi-box-arrow-right me-2"></i>
                        <span>Logout</span>
                    </a>
                </li>
            </ul>
        </div>
    </nav>

    <!-- MAIN CONTENT -->
    <div class="flex-grow-1 d-flex flex-column">

        <!-- HEADER -->
        <div class="header d-flex align-items-center px-3">
            <!-- Mobile toggle -->
            <button class="btn btn-outline-dark d-md-none me-2" type="button" data-bs-toggle="collapse" data-bs-target="#sidebarMenu">
                <i class="bi bi-list"></i>
            </button>
            <h6 class="mb-0">Campus Event Management System</h6>

            <!-- SEARCH FORM on right -->
            <form class="d-flex ms-auto" action="showUpcomingEvents" method="get">
                <input class="form-control form-control-sm me-2" type="search" name="query" placeholder="Search Event" aria-label="Search"  onkeyup="searchByName(this.value)"
                >
                <button class="btn btn-outline-success btn-sm" type="submit"><i class="bi bi-search"></i></button>
            </form>
        </div>

        <!-- CONTENT -->
        <div class="container-fluid py-4 flex-grow-1">

            <!-- DASHBOARD CARDS -->
            <div class="row g-4 px-3">
                <div class="col-6 col-md-3">
                    <div class="card dashboard-card text-center">
                        <div class="card-body">
                            <h6>Register Event</h6>
                            <a href="showUpcomingEvents" class="btn btn-success btn-sm">Register</a>
                        </div>
                    </div>
                </div>
                <div class="col-6 col-md-3">
                    <div class="card dashboard-card text-center">
                        <div class="card-body">
                            <h6>Upcoming Events</h6>
                            <a href="showUpcomingEvents" class="btn btn-primary btn-sm">View</a>
                        </div>
                    </div>
                </div>
                <div class="col-6 col-md-3">
                    <div class="card dashboard-card text-center">
                        <div class="card-body">
                            <h6>Previous Events</h6>
                            <a href="#" class="btn btn-info btn-sm text-white">View</a>
                        </div>
                    </div>
                </div>
                <div class="col-6 col-md-3">
                    <div class="card dashboard-card text-center">
                        <div class="card-body">
                            <h6>My Events</h6>
                            <a href="getRegEvent" class="btn btn-warning btn-sm">Open</a>
                        </div>
                    </div>
                </div>
            </div>

            <!-- UPCOMING EVENTS TABLE -->
            <%
            if (request.getAttribute("showRegister") != null) {
            %>
            <h4 class="mt-4 px-3">Available Events</h4>
            <div class="table-wrapper mx-3">
                <table  class="table table-bordered table-striped fixed-table">
                    <thead class="table-dark">
                        <tr>
                            <th>Event Name</th>
                            <th>Date</th>
                            <th>Venue</th>
                            <th>Capacity</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody id="tbl">
                        <%
                        List<EventModel> events = (List<EventModel>) request.getAttribute("upcomingEvents");
                        if (events != null) {
                            for (EventModel e : events) {
                        %>
                        <tr>
                            <td><%=e.getName()%></td>
                            <td><%=e.getEventdate()%></td>
                            <td><%=e.getVenue()%></td>
                            <td><%=e.getCapacity()%></td>
                            <td>
                                <form action="applyEvent" method="post">
                                    <input type="hidden" name="eventId" value="<%=e.getEventid()%>">
                                    <button class="btn btn-success btn-sm">Apply</button>
                                </form>
                            </td>
                        </tr>
                        <%
                            }
                        }
                        %>
                    </tbody>
                </table>
            </div>
            <%
            }
            %>

            <!-- MY REGISTERED EVENTS -->
            <%
            if (request.getAttribute("showMyEvents") != null) {
            %>
            <h4 class="mt-4 px-3 d-flex justify-content-between">
                My Registered Events
                <a href="downloadReport" class="btn btn-danger btn-sm">
                    <i class="bi bi-file-earmark-pdf"></i> Download PDF
                </a>
            </h4>
            <div class="table-wrapper mx-3">
                <table class="table table-bordered table-striped fixed-table">
                    <thead class="table-dark">
                        <tr>
                            <th>Event Name</th>
                            <th>Venue</th>
                            <th>Event Date</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                        List<MyRegistrationEventModel> myEvents = (List<MyRegistrationEventModel>) request.getAttribute("myEvents");
                        if (myEvents != null && !myEvents.isEmpty()) {
                            for (MyRegistrationEventModel e : myEvents) {
                        %>
                        <tr>
                            <td><%=e.getEventName()%></td>
                            <td><%=e.getVenue()%></td>
                            <td><%=e.getEventDate()%></td>
                        </tr>
                        <%
                            }
                        } else {
                        %>
                        <tr>
                            <td colspan="3" class="text-center text-muted">No registered events found</td>
                        </tr>
                        <%
                        }
                        %>
                    </tbody>
                </table>
            </div>
            <%
            }
            %>

        </div>

        <!-- FOOTER -->
        <div class="footer text-center">© 2025 Campus Event Management System</div>

    </div>
</div>

<!-- Bootstrap JS Bundle (for collapse sidebar) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script type="text/javascript" src="JS/StudentDashboard.js"></script>



<%
String msg = (String) request.getAttribute("msg");
if (msg != null) {
%>
<script>
document.addEventListener("DOMContentLoaded", function () {
    <% if ("success".equals(msg)) { %>
        Swal.fire({
            icon: 'success',
            title: 'Applied Successfully!',
            text: 'You have been registered for the event.',
            confirmButtonColor: '#198754'
        });
    <% } else if ("already".equals(msg)) { %>
        Swal.fire({
            icon: 'warning',
            title: 'Already Registered',
            text: 'You have already applied for this event.',
            confirmButtonColor: '#f59e0b'
        });
    <% } %>
});
</script>
<%
}
%>



</body>
</html>
