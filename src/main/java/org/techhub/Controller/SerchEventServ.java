package org.techhub.Controller;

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
import java.util.List;

@WebServlet("/searchEvent")
public class SerchEventServ extends HttpServlet {
    private EventService service = new EventServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String ename = request.getParameter("ename");

        List<EventModel> filteredEvents = service.searchEventsByName(ename);

        for (EventModel e : filteredEvents) {
            out.println("<tr>");
            out.println("<td>" + e.getName() + "</td>");
            out.println("<td>" + e.getEventdate() + "</td>");
            out.println("<td>" + e.getVenue() + "</td>");
            out.println("<td>" + e.getCapacity() + "</td>");
            out.println("<td>");
            out.println("<form action='applyEvent' method='post'>");
            out.println("<input type='hidden' name='eventId' value='" + e.getEventid() + "'>");
            out.println("<button class='btn btn-success btn-sm'>Apply</button>");
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
        }
    }



	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
