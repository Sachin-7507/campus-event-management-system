package org.techhub.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.Model.EventModel;
import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;

@WebServlet("/addEvent")
public class AddEventServlet extends HttpServlet {
	
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String name = request.getParameter("name");
        String eventDate = request.getParameter("eventdate");
        String venue = request.getParameter("venue");
        String capacityStr = request.getParameter("capacity");

        int capacity = Integer.parseInt(capacityStr); 
        
        
        EventModel model = new EventModel();
        model.setName(name);
        model.setEventdate(eventDate);
        model.setVenue(venue);
        model.setCapacity(capacity);
        
        
		EventService eventService = new EventServiceImpl();
		boolean b=eventService.isAddEvent(model);
		if (b) {
		    request.setAttribute("msg", "success"); // For SweetAlert
		    request.setAttribute("openSection", "event"); // New attribute
		    RequestDispatcher rd = request.getRequestDispatcher("AdminDashboard.jsp");
		    rd.forward(request, response);
		} else {
		    request.setAttribute("msg", "fail");
		    request.setAttribute("openSection", "event");
		    RequestDispatcher rd = request.getRequestDispatcher("AdminDashboard.jsp");
		    rd.forward(request, response);
		}

	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
