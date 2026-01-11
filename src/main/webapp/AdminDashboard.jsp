
<%@page import="org.techhub.Services.EventServiceImpl"%>
<%@page import="org.techhub.Services.EventService"%>
<%@page import="org.techhub.Model.EventModel"%>
<%@page import="org.techhub.Model.StudentModel"%>
<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="CSS/AdminDashboard.css">

</head>
<body>

	<div class="page-wrapper">

		<!-- SIDEBAR -->
		<div class="sidebar">
			<h5 class="text-center text-white py-3">Admin Panel</h5>
			<a href="#" onclick="showDashboard()">Dashboard</a> <a href="#"
				onclick="showEvents()">Event Master</a> <a href="#"
				onclick="showStudents()">Student Master</a> <a href="logout">
				Logout</a>
		</div>


		<div class="content-wrapper">

			<!-- HEADER -->
			<div class="header d-flex justify-content-between align-items-center">
				<h6 class="mb-0">Campus Event Management System</h6>
				<span>Welcome, Admin</span>
			</div>

			<!-- CENTER CONTENT (NO SCROLL) -->
			<div class="content-area">

				<!-- DASHBOARD -->
				<div id="dashboardSection" class="section">

					<h4>Welcome to Admin Panel</h4>
					<p>Centralized dashboard for managing campus events and student
						records.</p>
				</div>


				<!-- EVENT SECTION -->
				<div id="eventSection" class="section">
					<h4 class="mb-3">Event Management</h4>

					<!-- EVENT MASTER CARDS -->
					<div class="row g-4">

						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>Add Event</h6>
									<a href="addEvent.jsp" class="btn btn-primary btn-sm">Add
										Event</a>
								</div>
							</div>
						</div>


						<!-- VIEW EVENTS -->
						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>View Events</h6>
									<button class="btn btn-success btn-sm"
										onclick="window.location.href='viewEvents'">View</button>

								</div>
							</div>
						</div>

						<!-- UPCOMING EVENTS -->
						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>Upcoming Events</h6>
									<a href="showUpcomingEvents" class="btn btn-warning btn-sm">Open</a>
								</div>
							</div>
						</div>

						<!-- EVENT REPORT -->
						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>Event Report</h6>
									<a href="eventReport.jsp" class="btn btn-info btn-sm">Open</a>
								</div>
							</div>
						</div>
					</div>

					


					<!-- VIEW EVENTS TABLE -->
					<div id="viewEventSection" class="view-event-section">
						<h4 class="mb-3">All Events</h4>

						<div class="table-scroll-container">
							<table class="table table-bordered table-striped mb-0">
								<thead class="table-dark">
									<tr>
										<th>ID</th>
										<th>Event Name</th>
										<th>Date</th>
										<th>Venue</th>
										<th>Capacity</th>
										<th>Action</th>
									</tr>
								</thead>
								<tbody>
									<%
									List<EventModel> list = (List<EventModel>) request.getAttribute("eventList");
									if (list != null) {
										for (EventModel ev : list) {
									%>
									<tr>
										<td><%=ev.getEventid()%></td>
										<td><%=ev.getName()%></td>
										<td><%=ev.getEventdate()%></td>
										<td><%=ev.getVenue()%></td>
										<td><%=ev.getCapacity()%></td>
										<td class="text-center"><a
											href="updateEvent?eventId=<%=ev.getEventid()%>"
											class="btn btn-warning btn-sm">Update</a> <a
											href="deleteEvent?eventId=<%=ev.getEventid()%>"
											class="btn btn-danger btn-sm""> Delete </a></td>
									</tr>
									<%
									}
									}
									%>
								</tbody>
							</table>
						</div>
					</div>


					<!-- UPDATE EVENT CARD (HIDDEN BY DEFAULT) -->
					<div id="updateEventCard" class="card dashboard-card"
						style="display: none; margin-top: 20px; max-width: 600px; margin: auto;">

						<div class="card-body">
							<h5 class="card-title text-center">Update Event</h5>

							<form action="finalUpdateEvent" method="post">

								<!-- hidden event id -->
								<input type="hidden" name="eventid" value="${event.eventid}" />

								<div class="mb-3">
									<label class="form-label">Event Name</label> <input type="text"
										name="name" class="form-control" value="${event.name}"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Event Date</label> <input type="date"
										name="eventdate" class="form-control"
										value="${event.eventdate}" required>
								</div>

								<div class="mb-3">
									<label class="form-label">Venue</label> <input type="text"
										name="venue" class="form-control" value="${event.venue}"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Capacity</label> <input type="number"
										name="capacity" class="form-control" value="${event.capacity}"
										required>
								</div>

								<div class="d-flex justify-content-between">
									<button type="submit" class="btn btn-warning">Update
										Event</button>

									<button type="button" class="btn btn-secondary"
										onclick="hideUpdateEventCard()">Cancel</button>
								</div>
							</form>
						</div>
					</div>
				</div>

				<!-- STUDENT SECTION -->
				<div id="studentSection" class="section">
					<h4 class="mb-3">Student Management</h4>
					<div class="row g-4">
						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>Register Student</h6>
									<a href="AddStudent.jsp" class="btn btn-primary btn-sm">Open</a>
								</div>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>View Students</h6>
									<a href="viewStudent" class="btn btn-success btn-sm">Open</a>
								</div>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>By Department</h6>
									<a href="studentsByDept.jsp" class="btn btn-warning btn-sm">Open</a>
								</div>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card dashboard-card text-center">
								<div class="card-body">
									<h6>Student Report</h6>
									<a href="studentReport.jsp" class="btn btn-info btn-sm">Open</a>
								</div>
							</div>
						</div>
					</div>
				</div>


				<!-- VIEW STUDENTS TABLE -->
				<div id="viewStudentSection" class="view-event-section"
					style="display: none;">
					<h4 class="mb-3">All Students</h4>

					<div class="table-scroll-container">
						<table class="table table-bordered table-striped mb-0">
							<thead class="table-dark">
								<tr>
									<th>ID</th>
									<th>Name</th>
									<th>Email</th>
									<th>Department</th>
									<th>Contact</th>
									<th>Action</th>
								</tr>
							</thead>
							<tbody>
								<%
								List<StudentModel> slist = (List<StudentModel>) request.getAttribute("studentList");

								if (slist != null) {
									for (StudentModel st : slist) {
								%>
								<tr>
									<td><%=st.getStudentId()%></td>
									<td><%=st.getName()%></td>
									<td><%=st.getEmail()%></td>
									<td><%=st.getDept()%></td>
									<td><%=st.getContact()%></td>
									<td class="text-center"><a
										href="updateStudent?studentId=<%=st.getStudentId()%>"
										class="btn btn-warning btn-sm">Update</a> <a
										href="deleteStudent?studentId=<%=st.getStudentId()%>"
										class="btn btn-danger btn-sm">Delete</a></td>
								</tr>
								<%
								}
								}
								%>
							</tbody>
						</table>
					</div>
				</div>

			</div>

			<div class="footer">© 2025 Campus Event Management System</div>

		</div>
	</div>

	<script src="JS/AdminDashboard.js"></script>

	<script>
		window.onload = function() {
	<%if (request.getAttribute("event") != null) {%>
		showUpdateEvent();
	<%} else if (request.getAttribute("eventList") != null) {%>
		showEvents();
			document.getElementById("viewEventSection").style.display = "block";
	<%} else if (request.getAttribute("studentList") != null) {%>
		showStudents();
			document.getElementById("viewStudentSection").style.display = "block";
	<%} else {%>
		showDashboard();
	<%}%>
		};
	</script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>



