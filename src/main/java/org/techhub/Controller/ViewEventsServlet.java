package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.module.ModuleDescriptor.Requires;
import java.util.List;

import org.techhub.Model.EventModel;
import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;

@WebServlet("/viewEvents")
public class ViewEventsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		EventService service = new EventServiceImpl();
        List<EventModel> list = service.getAllEvents();
        request.setAttribute("eventList", list);
        RequestDispatcher rd=request.getRequestDispatcher("AdminDashboard.jsp");
        rd.forward(request, response);
             
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
