package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;
import org.techhub.Services.LoginService;
import org.techhub.Services.LoginServiceImpl;
import org.techhub.Services.RegistrationService;
import org.techhub.Services.RegistrationServiceImpl;
import org.techhub.Services.StudentServiceImpl;

@WebServlet("/applyEvent")
public class ApplyEventServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		PrintWriter out = response.getWriter();

		if (session == null || session.getAttribute("studentId") == null) {
			response.sendRedirect("Login.jsp");
			return;
		}

		int studentId = (int) session.getAttribute("studentId");
		int eventId = Integer.parseInt(request.getParameter("eventId"));
		//System.out.println(studentId + "\t" + eventId);

		RegistrationService regService = new RegistrationServiceImpl();
		boolean b = regService.registerStudentToEvent(studentId, eventId);

		request.setAttribute("msg", b ? "success" : "already");

//		if(b) {
//			out.write("Resister Successfully..");
//		}
//		else {
//			out.write("NOt Resister");
//		}

		RequestDispatcher rd = request.getRequestDispatcher("showUpcomingEvents");
		rd.forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

}
