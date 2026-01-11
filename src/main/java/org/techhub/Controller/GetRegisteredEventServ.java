package org.techhub.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Services.RegistrationService;
import org.techhub.Services.RegistrationServiceImpl;

@WebServlet("/getRegEvent")
public class GetRegisteredEventServ extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 HttpSession session = request.getSession(false);
	        if (session == null || session.getAttribute("studentId") == null) {
	            response.sendRedirect("Login.jsp");
	            return;
	        }

	        int studentId = (int) session.getAttribute("studentId");

	        RegistrationService service = new RegistrationServiceImpl();
	        List<MyRegistrationEventModel> list = service.getRegisteredEvent(studentId);

	        request.setAttribute("myEvents", list);
	        request.setAttribute("showMyEvents", true);

	        request.getRequestDispatcher("StudentDashboard.jsp")
	               .forward(request, response);
	 
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
