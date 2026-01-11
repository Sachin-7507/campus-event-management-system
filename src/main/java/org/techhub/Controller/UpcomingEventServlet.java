package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import org.techhub.Model.EventModel;
import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;

@WebServlet("/showUpcomingEvents")
public class UpcomingEventServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("username") == null) {
		    response.sendRedirect("Login.jsp");
		    return;
		}


        EventService service = new EventServiceImpl();
        List<EventModel> list = service.getUpcomingEvents();

        request.setAttribute("upcomingEvents", list);
        request.setAttribute("showRegister", true);

        RequestDispatcher rd = request.getRequestDispatcher("StudentDashboard.jsp");
        rd.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
