package org.techhub.Controller;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.Services.EventService;
import org.techhub.Services.EventServiceImpl;


@WebServlet("/deleteEvent")
public class DeleteEventServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		int eventId = Integer.parseInt(request.getParameter("eventId"));
		EventService service = new EventServiceImpl();                 
		boolean b = service.isDeleteEvent(eventId);
		if(b){
			RequestDispatcher rd1=request.getRequestDispatcher("viewEvents");
			rd1.forward(request, response);
		}
		else {
			out.write("<h1>Event Not deleted</h1>");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
